cmake_minimum_required(VERSION 3.22.1)
project(blenderoid LANGUAGES CXX)

add_library(blenderoid SHARED native-lib.cpp)
find_library(log-lib log)
target_compile_features(blenderoid PRIVATE cxx_std_17)
target_compile_options(blenderoid PRIVATE -Wall -Wextra)
target_link_libraries(blenderoid PRIVATE ${log-lib})
