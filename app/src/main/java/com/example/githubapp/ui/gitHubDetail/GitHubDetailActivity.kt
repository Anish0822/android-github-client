package com.example.githubapp.ui.gitHubDetail

import android.os.Bundle
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import com.example.githubapp.R
import com.example.githubapp.api.response.GitHubUserListResponseItem
import com.example.githubapp.base.BaseActivity
import com.example.githubapp.databinding.ActivityGitHubDetailBinding
import com.example.githubapp.utils.Constant
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class GitHubDetailActivity : BaseActivity(), GitHubDetailNavigator {
    private lateinit var binding: ActivityGitHubDetailBinding
    private val viewModel: GitHubDetailViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_git_hub_detail)
        setContentView(binding.root)

        binding.viewModel = viewModel
        binding.lifecycleOwner = this
        viewModel.navigator = this

        val repository: GitHubUserListResponseItem? =
            intent.getParcelableExtra(Constant.REPO_DETAILS)
        repository?.let { repo ->
            with(binding) {
                initToolBarTitle(repo.name.toString())
                tvRepoDescription.text = repo.description
                tvRepoOwner.text = repo.owner?.login
                tvRepoStars.text = repo.stargazersCount.toString()
                tvRepoLanguage.text = repo.language
            }
        }
    }

    override fun onBackClicked() {
        onSystemBackClickEvent()
    }

    override fun showMessage(error: String?) {
        error?.let {
            showMessage(error)
        }
    }
}
