package com.example.githubapp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.githubapp.R
import com.example.githubapp.api.response.GitHubUserListResponseItem
import com.example.githubapp.databinding.RowListItemBinding
import com.example.githubapp.listner.OnGitHubItemClickListener

class GitHubSearchListAdapter(
    private val listener: OnGitHubItemClickListener
) : RecyclerView.Adapter<GitHubSearchListAdapter.GitHubViewHolder>() {

    private val repositoryList = mutableListOf<GitHubUserListResponseItem>()

    fun updateList(newList: List<GitHubUserListResponseItem>) {
        repositoryList.clear()
        repositoryList.addAll(newList)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GitHubViewHolder {
        val binding: RowListItemBinding = DataBindingUtil.inflate(
            LayoutInflater.from(parent.context),
            R.layout.row_list_item,
            parent,
            false
        )
        return GitHubViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GitHubViewHolder, position: Int) {
        holder.bind(repositoryList[position])
    }

    override fun getItemCount(): Int = repositoryList.size

    inner class GitHubViewHolder(private val binding: RowListItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(repository: GitHubUserListResponseItem) {
            binding.repository = repository
            binding.executePendingBindings()
            binding.root.setOnClickListener {
                listener.onItemClicked(repository)
            }
        }
    }
}