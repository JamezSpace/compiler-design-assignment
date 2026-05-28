package q3;

import java.util.List;

public class SimpleParser {
    enum Type {
        NOUN, VERB, PRONOUN, PREP, MODIFIER
    }

    List<Type> tokensType;
    SimpleParser(String[] tokenStreams) {
        // convert into their corresponding enum type
        for (String token : tokenStreams) {
            switch (token) {
                case "pronoun":
                    tokensType.add(Type.PRONOUN);
                    break;
                case "noun":
                    tokensType.add(Type.NOUN);
                    break;
                case "verb":
                    tokensType.add(Type.VERB);
                    break;
                case "prep":
                    tokensType.add(Type.PRONOUN);
                    break;
                case "adjective":
                    tokensType.add(Type.MODIFIER);
                    break;
            }    
        }
    }

    
}
