package org.example;

public class TestAutomaton {

    public enum State {
        S("S"),
        ONE("1"),
        TWO("2"),
        THREE("3"),
        F("F");

        private final String label;

        State(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private State currentState;

    public TestAutomaton() {
        this.currentState = State.S;
    }

    public State processString(String input) {
        this.currentState = State.S;
        if (input == null) {
            return currentState;
        }

        for (int i = 0; i < input.length(); i++) {
            processChar(input.charAt(i));
        }
        return currentState;
    }

    private void processChar(char c) {
        switch (currentState) {
            case S -> {
                if (c == 'T') {
                    currentState = State.ONE;
                }
            }
            case ONE -> {
                if (c == 'E') {
                    currentState = State.TWO;
                } else if (c == 'T') {
                    currentState = State.ONE;
                } else {
                    currentState = State.S;
                }
            }
            case TWO -> {
                if (c == 'S') {
                    currentState = State.THREE;
                } else if (c == 'T') {
                    currentState = State.ONE;
                } else {
                    currentState = State.S;
                }
            }
            case THREE -> {
                if (c == 'T') {
                    currentState = State.F;
                } else {
                    currentState = State.S;
                }
            }
            case F -> {
            }
        }
    }
}
