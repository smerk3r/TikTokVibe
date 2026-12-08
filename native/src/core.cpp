#include "tiktokvibe/core.hpp"
#include <algorithm>

namespace tiktokvibe {
std::string relative_time(std::chrono::system_clock::time_point published,
                          std::chrono::system_clock::time_point now) {
    auto seconds = std::chrono::duration_cast<std::chrono::seconds>(now - published).count();
    if (seconds < 0) seconds = 0;
    if (seconds < 60) return std::to_string(seconds) + " sec. ago";
    auto minutes = seconds / 60;
    if (minutes < 60) return std::to_string(minutes) + " min. ago";
    auto hours = minutes / 60;
    if (hours < 24) return std::to_string(hours) + " hr. ago";
    auto days = hours / 24;
    if (days < 7) return std::to_string(days) + " days ago";
    auto weeks = days / 7;
    if (weeks < 5) return std::to_string(weeks) + " weeks ago";
    auto months = days / 30;
    if (months < 12) return std::to_string(std::max(1LL, months)) + " months ago";
    return std::to_string(std::max(1LL, days / 365)) + " years ago";
}
}
