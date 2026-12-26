class SqueakyClean {
    static String clean(String identifier) {
       char[] chars = identifier.toCharArray();

       StringBuilder builder = new StringBuilder();
       for (int i=0; i<chars.length; i++){
           if (Character.isWhitespace(chars[i])){
               builder.append('_');
           }
           if (Character.isLetter(chars[i])){
               builder.append(chars[i]);
           }
       }
    }
}
