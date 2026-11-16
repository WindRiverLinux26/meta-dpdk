include dpdk.inc

SRC_URI = "git://github.com/MarvellEmbeddedProcessors/marvell-dpdk-sdk.git;protocol=https;branch=dpdk-25.11-release"
SRC_URI += " file://0001-config-meson-get-cpu_instruction_set-from-meson-opti.patch \
             file://0001-meson.build-march-and-mcpu-already-passed-by-Yocto.patch \
             file://0001-drivers-net-octeontx-fix-build-issue.patch \
             file://0001-marvell-ci-update-Python-shebangs-to-python3.patch \
"

# tag dpdk25.11-v26.10
SRCREV = "3958ab300e81e1e2b55f65ffbc20710fdd7e60a6"

COMPATIBLE_MACHINE = "null"

RDEPENDS:${PN} += "bash"

PACKAGES =+ "${PN}-examples ${PN}-tools"

FILES:${PN} += " ${bindir}/dpdk-testpmd \
		 ${bindir}/dpdk-proc-info \
		 ${libdir}/*.so* \
		 ${libdir}/dpdk/pmds-26.0/*.so* \
		 "
FILES:${PN}-examples = " \
	${prefix}/share/dpdk/examples/* \
	"

FILES:${PN}-tools = " \
    ${bindir}/dpdk-pdump \
    ${bindir}/dpdk-test \
    ${bindir}/dpdk-test-* \
    ${bindir}/dpdk-*.py \
    "

INSANE_SKIP:${PN} = "dev-so"
DEFAULT_PREFERENCE = "-1"
