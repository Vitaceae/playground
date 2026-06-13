SUMMARY = "Foo dummy recipe"
DESCRIPTION = "a dummy test recipe"
LICENSE = "MIT"

SRC_URI = " \
    file://foo.cpp \
    file://foo.h \
    file://foo.sh \
"

S = "${UNPACKDIR}"

do_install() {
    install -d ${D}${bindir}
    install -m 0755 foo.sh ${D}${bindir}/foo.sh
}
