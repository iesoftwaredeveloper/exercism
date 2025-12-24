class Acronym {

    static String abbreviate(String phrase) {
        String s = ''
        String[] tokens = phrase.tokenize('- ')
        tokens.each {
            s +=  it.replaceAll("\\p{Punct}", "")[0]
        }
        return s.toUpperCase()
    }

}