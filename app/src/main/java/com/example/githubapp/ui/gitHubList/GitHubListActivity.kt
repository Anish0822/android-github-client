package com.example.githubapp.ui.gitHubList

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.githubapp.R
import com.example.githubapp.api.response.GitHubUserListResponseItem
import com.example.githubapp.base.BaseActivity
import com.example.githubapp.databinding.ActivityGitHubListBinding
import com.example.githubapp.listner.OnGitHubItemClickListener
import com.example.githubapp.ui.adapter.GitHubListAdapter
import com.example.githubapp.ui.gitHubDetail.GitHubDetailActivity
import com.example.githubapp.ui.gitHubSearch.GitHubListSearchActivity
import com.example.githubapp.ui.setting.SettingActivity
import com.example.githubapp.utils.Constant
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class GitHubListActivity : BaseActivity(), GitHubListNavigator, OnGitHubItemClickListener {
    private lateinit var binding: ActivityGitHubListBinding
    private val viewModel: GitHubListViewModel by viewModels()
    private lateinit var adapter: GitHubListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_git_hub_list)
        setContentView(binding.root)
        binding.viewModel = viewModel
        binding.lifecycleOwner = this
        viewModel.navigator = this

        initToolBarTitle(getString(R.string.github_repository))
        binding.toolbar.ivSearch.visibility = View.VISIBLE
        binding.toolbar.ivSetting.visibility = View.VISIBLE
        binding.toolbar.imgBackArrow.visibility = View.GONE
        setupRecyclerView()
        observeViewModel()
        viewModel.fetchRepositories()

    }

    private fun setupRecyclerView() {
        adapter = GitHubListAdapter(this)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.repositories.observe(this) { repositories ->
            repositories?.let { adapter.updateList(it) }
        }
    }

    override fun onSearchClicked() {
        val intent = Intent(this@GitHubListActivity, GitHubListSearchActivity::class.java)
        navigateToActivity(intent)
    }

    override fun onSettingClicked() {
        val intent = Intent(this@GitHubListActivity, SettingActivity::class.java)
        navigateToActivity(intent)
    }

    override fun onItemClicked(repository: GitHubUserListResponseItem) {
        val intent = Intent(this, GitHubDetailActivity::class.java).apply {
            putExtra(Constant.REPO_DETAILS, repository)
        }
        startActivity(intent)
    }

    override fun showMessage(error: String?) {
        error?.let {
            Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
        }
    }
}
