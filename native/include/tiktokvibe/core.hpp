#pragma once
#include <string>
#include <chrono>

namespace tiktokvibe {
    // Returns a compact relative time label for a Unix timestamp.
    std::string relative_time(std::chrono::system_clock::time_point published,
                              std::chrono::system_clock::time_point now);
}
