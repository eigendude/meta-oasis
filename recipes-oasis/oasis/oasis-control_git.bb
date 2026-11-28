require oasis-ament-python.inc
require oasis-systemd.inc

ROS_CN = "oasis"
ROS_BPN = "oasis_control"

OASIS_SYSTEMD_SERVICE = "oasis_control.service"

RDEPENDS:${PN}:append = " \
    geometry-msgs \
    message-filters \
    nav-msgs \
    oasis-drivers-py \
    oasis-home \
    oasis-msgs \
    oasis-visualization \
    python3-numpy \
    sensor-msgs \
    std-msgs \
    tf2-msgs \
    tf2-ros \
"
