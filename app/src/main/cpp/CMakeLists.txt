# CMakeLists.txt for Momo Voice native layer
# Integrates Whisper.cpp for on-device speech-to-text

cmake_minimum_required(VERSION 3.22.1)
project("momovoice_native" LANGUAGES CXX)

# Whisper.cpp will be added as a submodule or pre-built library
# TODO: Add whisper.cpp sources
# add_subdirectory(whisper.cpp)

# Native library
add_library(momovoice_native SHARED
    momovoice_jni.cpp
)

# Include paths
# include_directories(whisper.cpp/include)

# Link libraries
# target_link_libraries(momovoice_native
#     whisper
#     android
#     log
# )

# C++ standard
set_target_properties(momovoice_native PROPERTIES
    CXX_STANDARD 17
    CXX_STANDARD_REQUIRED ON
)