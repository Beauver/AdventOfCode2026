ArrayList<Integer> input = new ArrayList<>();
//number, duplicate amount
HashMap<Integer, Integer> numberRarity = new HashMap<>();

void main() throws IOException {
    List<String> lines = Files.readAllLines(Path.of("src/main/resources/input.txt"));

    for(String line : lines){
        if(line.trim().isEmpty())
            continue;

        input.add(Integer.parseInt(line));
    }

    setNumberRarity();
    int[] mostCommon = getMostCommonNumbers();
    int mostCommonMult = mostCommon[0] * mostCommon[1] * mostCommon[2];
    IO.println("The multiplication of the most 3 common numbers are " + mostCommonMult);

    int[] leastCommon = getLeastCommonNumbers();
    int leastCommonMult = leastCommon[0] * leastCommon[1] * leastCommon[2];
    IO.println("The multiplication of the most 3 common numbers are " + leastCommonMult);

}

void setNumberRarity(){
    for(int in : input){
        if(numberRarity.get(in) != null){
            int numberAmount = numberRarity.get(in);

            numberAmount++;
            numberRarity.put(in, numberAmount);
        }else{
            numberRarity.put(in, 1);
        }
    }
}

int[] getMostCommonNumbers(){
    return numberRarity.entrySet().stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
            .limit(3)
            .mapToInt(Map.Entry::getKey)
            .toArray();
}

int[] getLeastCommonNumbers(){
    return numberRarity.entrySet().stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue())
            .limit(3)
            .mapToInt(Map.Entry::getKey)
            .toArray();
}