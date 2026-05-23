package br.com.estremote.tutorial_graphql;

record Post(String id, String content){

}

record Comment(String id, String content, String postId ){

}