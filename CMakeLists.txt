cmake_minimum_required(VERSION 3.20)

project(winterfmt-clang-format VERSION 23.1.7 LANGUAGES C CXX)

find_package(LLVM CONFIG REQUIRED)
find_package(Clang CONFIG REQUIRED)

# Embed the winterfmt style as the default Java style in the binary. Project
# .clang-format files still override individual settings.
file(READ "${CMAKE_CURRENT_SOURCE_DIR}/.clang-format" WINTERFMT_STYLE_YAML)
file(WRITE "${CMAKE_CURRENT_BINARY_DIR}/WinterfmtStyle.inc"
	"static const char WinterfmtStyleYAML[] = R\"winterfmt(\n${WINTERFMT_STYLE_YAML}\n)winterfmt\";\n")
set_property(DIRECTORY APPEND PROPERTY CMAKE_CONFIGURE_DEPENDS
	"${CMAKE_CURRENT_SOURCE_DIR}/.clang-format")

file(GLOB CLANG_FORMAT_SOURCES CONFIGURE_DEPENDS
	"${CMAKE_CURRENT_SOURCE_DIR}/llvm-project/clang/lib/Format/*.cpp")

add_executable(winterfmt-clang-format
	"${CMAKE_CURRENT_SOURCE_DIR}/llvm-project/clang/tools/clang-format/ClangFormat.cpp"
	${CLANG_FORMAT_SOURCES})

set_target_properties(winterfmt-clang-format PROPERTIES OUTPUT_NAME clang-format)

target_include_directories(winterfmt-clang-format PRIVATE
	"${CMAKE_CURRENT_BINARY_DIR}"
	"${CMAKE_CURRENT_SOURCE_DIR}/llvm-project/clang/include"
	"${CMAKE_CURRENT_SOURCE_DIR}/llvm-project/clang/lib/Format"
	${LLVM_INCLUDE_DIRS}
	${CLANG_INCLUDE_DIRS})

target_compile_features(winterfmt-clang-format PRIVATE cxx_std_17)
target_compile_options(winterfmt-clang-format PRIVATE
	-fvisibility=hidden
	-fvisibility-inlines-hidden)
target_link_libraries(winterfmt-clang-format PRIVATE clang-cpp LLVM)

set_target_properties(winterfmt-clang-format PROPERTIES
	BUILD_WITH_INSTALL_RPATH TRUE
	INSTALL_RPATH "$ORIGIN/../lib")

install(TARGETS winterfmt-clang-format RUNTIME DESTINATION bin)