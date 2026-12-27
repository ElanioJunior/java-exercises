class SqueakyClean {
    static String clean(String identifier) {
       char[] chars = identifier.toCharArray();

       StringBuilder builder = new StringBuilder();
       for (int i=0; i<chars.length; i++){
           if (Character.isWhitespace(chars[i])){
               builder.append('_');
           }
           else if (Character.isDigit(chars[i])){
                continue;
           }
           else if (chars[i]=='-'){
               if(i+1< chars.length&&Character.isLetter(chars[i+1])){
               chars[i+1]=Character.toUpperCase(chars[i+1]);
           }}
           else {
           builder.append(chars[i]);}
       }
       String builString = builder.toString();
       return builString;
    }
}
