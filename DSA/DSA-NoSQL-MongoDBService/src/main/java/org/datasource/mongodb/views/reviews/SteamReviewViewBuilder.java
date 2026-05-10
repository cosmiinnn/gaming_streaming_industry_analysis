package org.datasource.mongodb.views.reviews;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.datasource.mongodb.MongoDataSourceConnector;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class SteamReviewViewBuilder {

    @Autowired
    private MongoDataSourceConnector connector;

    public List<SteamReviewView> build() {
        List<SteamReviewView> views = new ArrayList<>();

        try {
            MongoDatabase database = connector.getMongoDatabase();

            MongoCollection<Document> collection = database.getCollection("steam_reviews");

            for (Document doc : collection.find().limit(1000)) {
                SteamReviewView view = new SteamReviewView();

                view.setId(doc.getObjectId("_id").toString());
                view.setAppId(doc.getInteger("app_id"));
                view.setAppName(doc.getString("app_name"));
                view.setReviewText(doc.getString("review_text"));
                view.setReviewScore(doc.getInteger("review_score"));
                view.setReviewVotes(doc.getInteger("review_votes"));

                views.add(view);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return views;
    }
}