SUMMARY = "Start the memory watcher on provisioned AirLab hosts"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

inherit allarch systemd

SRC_URI = "file://oasis-airlab-memory.service"
SYSTEMD_SERVICE:${PN} = "oasis-airlab-memory.service"
RDEPENDS:${PN} = "python3-core screen"

do_install() {
    install -Dm0644 ${UNPACKDIR}/oasis-airlab-memory.service \
        ${D}${systemd_system_unitdir}/oasis-airlab-memory.service
}
