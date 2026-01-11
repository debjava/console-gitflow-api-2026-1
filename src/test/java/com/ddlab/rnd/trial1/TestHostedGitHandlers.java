package com.ddlab.rnd.trial1;

import java.io.File;
import java.util.Map;

import org.eclipse.jgit.lib.PersonIdent;
import org.eclipse.jgit.transport.UsernamePasswordCredentialsProvider;

import com.ddlab.rnd.git.model.UserAccount;
import com.ddlab.rnd.handler.HostedGitType;
import com.ddlab.rnd.handler.IGitHandler;
import com.ddlab.rnd.util.GitUtil;

public class TestHostedGitHandlers {

	private static void testGithub(String projDirPath) throws Exception {
		// For Github
		String gitType = "Github";
		String userName = "sambittechy@gmail.com";
		String gitToken = "XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX";

		UserAccount userAct = new UserAccount(userName, gitToken);

		IGitHandler gitHandler = HostedGitType.fromString(gitType).getGitHandler(userAct);
		System.out.println("Git Handler : " + gitHandler);

		String gitUserName = gitHandler.getUserName();
		System.out.println("User Name: " + gitUserName);
		
//		String[] repoNames = gitHandler.getAllRepositories();
//		System.out.println("Total repo names: "+repoNames.length);
//		for(String repoName : repoNames) {
//			System.out.println("Repo Name: "+repoName);
//		}
		
		String repositoryName = projDirPath.substring(projDirPath.lastIndexOf("/") + 1, projDirPath.length());
		System.out.println("repositoryName Name: " + repositoryName);
		
		boolean checkFlag = gitHandler.repoExists(repositoryName);
		System.out.println("Check Flag: " + checkFlag);
		
		if(!checkFlag) {
			System.out.println("Project can be pushed ....");
			
			String repoDesc = "A basic repo creation";
			createOnlineRepo(projDirPath, userAct, gitHandler, repoDesc);
			
		}
		
		if(GitUtil.gitDirExists(projDirPath)) {
			Map<String,String> userAndUrlMap = GitUtil.getUserAndCloneUrlMap(projDirPath);
			System.out.println("User Url Map: "+userAndUrlMap);
		}
	}
	
	private static void testGitlab(String projDirPath) throws Exception {
		// For Gitlab
		String gitType = "Gitlab";
		String userName = "sambittechy@gmail.com";
		String gitToken = "XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX";

		UserAccount userAct = new UserAccount(userName, gitToken);

		IGitHandler gitHandler = HostedGitType.fromString(gitType).getGitHandler(userAct);
		System.out.println("Git Handler : " + gitHandler);

		String gitUserName = gitHandler.getUserName();
		System.out.println("User Name: " + gitUserName);
		
//		String[] repoNames = gitHandler.getAllRepositories();
//		System.out.println("Total repo names: "+repoNames.length);
//		for(String repoName : repoNames) {
//			System.out.println("Repo Name: "+repoName);
//		}
		
		String repositoryName = projDirPath.substring(projDirPath.lastIndexOf("/") + 1, projDirPath.length());
		System.out.println("repositoryName Name: " + repositoryName);
		
		boolean checkFlag = gitHandler.repoExists(repositoryName);
		System.out.println("Check Flag: " + checkFlag);
		if(!checkFlag) {
			System.out.println("Project can be pushed ....");
			
			String repoDesc = "A basic repo creation";
			createOnlineRepo(projDirPath, userAct, gitHandler, repoDesc);
			
		}
		
		if(GitUtil.gitDirExists(projDirPath)) {
			Map<String,String> userAndUrlMap = GitUtil.getUserAndCloneUrlMap(projDirPath);
			System.out.println("User Url Map: "+userAndUrlMap);
		}
	}
	
	private static void testBitbucket(String projDirPath) throws Exception {
		// For Bitbucket
		String gitType = "Bitbucket";
		String userEmail = "sambittechy@gmail.com";
		String gitToken = "XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX";
		
		UserAccount userAct = new UserAccount(userEmail, gitToken);

		IGitHandler gitHandler = HostedGitType.fromString(gitType).getGitHandler(userAct);
		System.out.println("Git Handler : " + gitHandler);

		String gitUserName = gitHandler.getUserName();
		System.out.println("User Name: " + gitUserName);
		
//		String[] repoNames = gitHandler.getAllRepositories();
//		System.out.println("Total repo names: "+repoNames.length);
//		for(String repoName : repoNames) {
//			System.out.println("Repo Name: "+repoName);
//		}
		
		
//		GitUtil.readGitConfig(projDirPath); // TODO later
//		String gitTypeUserName = gitType + "_" + gitUserName;
//		System.out.println("gitUseName: " + gitTypeUserName);
		
		String repositoryName = projDirPath.substring(projDirPath.lastIndexOf("/") + 1, projDirPath.length());
		System.out.println("repositoryName Name: " + repositoryName);
		
		boolean checkFlag = gitHandler.repoExists(repositoryName);
		System.out.println("Check Flag: " + checkFlag);
		if(!checkFlag) {
			System.out.println("Project can be pushed ....");
			
			String repoDesc = "A basic repo creation";
			createOnlineRepo(projDirPath, userAct, gitHandler, repoDesc);
			
		}
//		GitUtil.readGitConfig(projDirPath);
//		if(GitUtil.gitDirExists(projDirPath)) {
//			Map<String,String> userAndUrlMap = GitUtil.getUserAndCloneUrlMap(projDirPath);
//			System.out.println("User Url Map: "+userAndUrlMap);
//		}
		
		
	}
	
	private static void createOnlineRepo(String projDirPath, UserAccount userAct, IGitHandler gitHandler, String repoDescription) {
		
		try {
			
			String userEmail = userAct.getUserName();
			String userToken = userAct.getToken();
			
			System.out.println("User Email: "+userEmail);
			System.out.println("User Token: "+userToken);
			
			File projDirFile = new File(projDirPath);
			
			String repoName = projDirFile.getName();
			System.out.println("Repo Name: "+repoName);
			
//			// Create a Hosted Repository
			String remoteCloneUrl = gitHandler.getCloneUrlAfterRepoCreation(repoName,repoDescription);
			
			
			
			boolean repoExistFlag = GitUtil.gitDirExists(projDirPath);
//			Map<String,String> userAndUrlMap = GitUtil.getUserAndCloneUrlMap(projDirPath);
			if( !repoExistFlag) {
				GitUtil.initializeRepo(projDirFile);
			}
			// Initialize repo
//			if(GitUtil.gitDirExists(projDirPath)) {
//				GitUtil.initializeRepo(projDirFile);
//				Map<String,String> userAndUrlMap = GitUtil.getUserAndCloneUrlMap(projDirPath);
//			}
			
			
			String gitUserName = gitHandler.getUserName();
			System.out.println("User Name: " + gitUserName);
			
			String gitTypeUserName = gitHandler.getGitType() + "_" + gitUserName;
			System.out.println("gitTypeUserName: " + gitTypeUserName);
			
			// Add Multi remote origin
			GitUtil.addMultiRemoteOrigin(projDirPath, gitTypeUserName, remoteCloneUrl);
//			
//			// Add all files
			GitUtil.addAllFiles(projDirPath);
			
//			// Commit
			PersonIdent author = new PersonIdent(gitUserName, userAct.getUserName());
			GitUtil.commit(projDirPath, author, "first commit");
	
			// Add a branch details
			GitUtil.addBranch(projDirPath);
			
			
			// Checkout main branch safely
			GitUtil.checkoutRepo(projDirPath);
	
			// Push
			UsernamePasswordCredentialsProvider credentialsProvider = new UsernamePasswordCredentialsProvider(gitUserName,
					userToken);
			GitUtil.multiPushRepo(projDirPath, gitTypeUserName, credentialsProvider);
			
			//Finally push the code
//			GitUtil.pushRepo(projDirPath, credentialsProvider);
//			GitUtil.multiPushRepo(projDirPath, gitTypeUserName, credentialsProvider);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) throws Exception {
		
		String projDirPath = "E:/testing-project-delete-later/spring-sample1";
		
//		testGithub(projDirPath);
//		testGitlab(projDirPath);
		testBitbucket(projDirPath);
	}

}
