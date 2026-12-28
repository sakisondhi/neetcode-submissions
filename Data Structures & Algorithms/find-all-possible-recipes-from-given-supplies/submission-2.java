class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        // indegrees of each recipe
        Map<String, Integer> recipeIngredientCount = new HashMap<>();
        int n = recipes.length;
        for(int i=0; i<n; i++){
            recipeIngredientCount.put(recipes[i], ingredients.get(i).size());
        }

        // map <ingredient, list<recipes>>
        Map<String, List<String>> ingredientRecipeList = new HashMap<>();
        for(int i=0; i<n; i++){
            for(int j=0; j<ingredients.get(i).size(); j++){
                ingredientRecipeList.computeIfAbsent(ingredients.get(i).get(j),
                                            k -> new ArrayList<>()).add(recipes[i]);
            }
        }

        List<String> res = new ArrayList<>();

        Queue<String> q = new ArrayDeque<>();

        for(String s: supplies){
            q.offer(s);
        }

        while(!q.isEmpty()){
            String currIngredient = q.poll();
            List<String> recipesSet = ingredientRecipeList.get(currIngredient);
            if(recipesSet==null) continue;

            for(String recipe: recipesSet){
                int inCount = recipeIngredientCount.get(recipe);
                recipeIngredientCount.put(recipe, --inCount);
                if(inCount==0){
                    q.offer(recipe);
                    res.add(recipe);
                }
            }
        }

        return res;
    }
}
