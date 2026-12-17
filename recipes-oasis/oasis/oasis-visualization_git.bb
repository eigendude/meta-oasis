require oasis-ament-cmake.inc

ROS_CN = "oasis"
ROS_BPN = "oasis_visualization"

DEPENDS:append = " \
    apriltag \
    apriltag-msgs \
    image-transport \
    oasis-msgs \
    opencv \
    rclcpp \
    rclcpp-components \
    sensor-msgs \
"

RDEPENDS:${PN}:append = " \
    bash \
"

# ROS component/core libraries are real runtime-loaded shared objects, not
# development symlinks. Keep unversioned .so files out of ${PN}-dev.
FILES_SOLIBSDEV = ""

FILES:${PN}:append = " \
    /opt/ros/${ROS2_DISTRO}/lib/*.so \
"
