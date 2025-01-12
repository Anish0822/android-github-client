package com.example.githubapp.ui.gitHubSearch

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.core.widget.addTextChangedListener
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.githubapp.R
import com.example.githubapp.api.response.GitHubUserListResponseItem
import com.example.githubapp.base.BaseActivity
import com.example.githubapp.databinding.ActivityGitHubListSearchBinding
import com.example.githubapp.listner.OnGitHubItemClickListener
import com.example.githubapp.ui.adapter.GitHubSearchListAdapter
import com.example.githubapp.ui.gitHubDetail.GitHubDetailActivity
import com.example.githubapp.utils.Constant
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*

@AndroidEntryPoint
class GitHubListSearchActivity : BaseActivity(), GitHubListSearchNavigator,
    OnGitHubItemClickListener {

    private lateinit var binding: ActivityGitHubListSearchBinding
    private val viewModel: GitHubListSearchViewModel by viewModels()
    private lateinit var adapter: GitHubSearchListAdapter
    private var searchJob: Job? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_git_hub_list_search)
        setContentView(binding.root)
        binding.viewModel = viewModel
        binding.lifecycleOwner = this
        viewModel.navigator = this
        initToolBarTitle(getString(R.string.lbl_search_repo))

        setupRecyclerView()
        setupSearchListener()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = GitHubSearchListAdapter(this)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun setupSearchListener() {
        binding.searchEditText.addTextChangedListener { query ->
            debounceSearch(query.toString())
        }
    }

    private fun debounceSearch(query: String) {
        searchJob?.cancel()
        searchJob = CoroutineScope(Dispatchers.Main).launch {
            delay(1000)
            if (query.isNotEmpty()) {
                viewModel.searchRepositories(query)
            }
        }
    }

    private fun observeViewModel() {
        viewModel.searchResults.observe(this) { searchResults ->
            adapter.updateList(searchResults)
        }
    }

    override fun onItemClicked(repository: GitHubUserListResponseItem) {
        val intent = Intent(this, GitHubDetailActivity::class.java)
        intent.putExtra(Constant.REPO_DETAILS, repository)
        startActivity(intent)
    }

    override fun onBackClicked() {
        onSystemBackClickEvent()
    }

    override fun showMessage(error: String?) {
        error?.let {
            Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
        }
    }
}