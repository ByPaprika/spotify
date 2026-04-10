package src.bot.plagins;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import src.bot.model.Account;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Reader {
    String linkJson;
    public Reader(String linkJson){
        this.linkJson = linkJson;
    }
    public List getAccounts() {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode rootNode = null;
        List<Account> accounts = null;
        try {
            rootNode = mapper.readTree(new File(linkJson));
            JsonNode accountsNode = rootNode.get("accounts");

            accounts = new ArrayList<>();
            for (JsonNode node : accountsNode) {
                Account acc = mapper.treeToValue(node, Account.class);
                accounts.add(acc);
            }


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return accounts;
    }

}
