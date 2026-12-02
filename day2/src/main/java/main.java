String jumpOrder = "roygbv";
int jumpCount = jumpOrder.length();
char[] characters;

void main(){
    IO.println("Enter string: ");
    String input = IO.readln();

    //part 1
    characters = input.toLowerCase().toCharArray();
    IO.println("Part 1 | Number of jumps: " + countJumps());

    //part 2
    characters = sortedArray();
    IO.println("Part 2 | Number of jumps: " + countJumps());
}

int countJumps(){
    int currentIndex = 0;
    int steps = 0;

    for(char c : characters){
        int nextIndex = jumpOrder.indexOf(c);

        if(nextIndex > currentIndex){
            steps += nextIndex - currentIndex;
        }else{
            steps += jumpCount + nextIndex - currentIndex;
        }

        currentIndex = nextIndex;
    }

    return steps;
}

char[] sortedArray() {
    String priority = "rvbgyo";
    char[] sorted = new char[characters.length];

    int id = 0;
    for (char p : priority.toCharArray()) {
        for (char c : characters) {
            if (c == p) {
                sorted[id++] = c;
            }
        }
    }

    return sorted;
}



