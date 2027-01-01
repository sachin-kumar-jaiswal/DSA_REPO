class Solution {
public:
    vector<int> toggleLightBulbs(vector<int>& bulbs) {
        // 100 light bulbs numbered 1 to 100, initially all off (false)
        vector<bool> isOn(101, false);
        
        // Toggle the state of each specified bulb
        for (int b : bulbs) {
            isOn[b] = !isOn[b];
        }
        
        // Collect all bulbs that remain on in ascending order
        vector<int> result;
        for (int i = 1; i <= 100; ++i) {
            if (isOn[i]) {
                result.push_back(i);
            }
        }
        
        return result;
    }
};