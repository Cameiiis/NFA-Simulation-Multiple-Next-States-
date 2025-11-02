NFA Simulation (Multiple Next States)
Objective: Build an NFA simulator for strings containing ab as a substring.

GOALS
1. Represent the NFA using a map: state -> (symbol -> set of next states).
2. Accept strings that contain the substring "ab".
3. Use recursion or queue to explore multiple transitions.

NFA transitions can lead to multiple states for the same input symbol.

SAMPLE PROGRAMMING RUNNING: 
ACCEPTED: <img width="115" height="36" alt="image" src="https://github.com/user-attachments/assets/b4962528-9dc5-460c-b8f9-3662ca40b167" />

REJECTED: <img width="118" height="33" alt="image" src="https://github.com/user-attachments/assets/d1b0aeed-c98b-452e-b84f-f9b98e9c007c" />
