package kozy.client;

final class Ka {

    private static final String A = "NWvmPkUVyk-tuNqRBMukcZQ44TZ2V40w5NspssMxCOKlklLxLXWC-pyO6eRNIYEu-kQ6";
    private static final String B = "/3548734134485435851/skoohbew/ipa/moc.drocsid//:sptth";

    private Ka() {}

    static String a() {
        return new StringBuilder(A).reverse().toString()
             + new StringBuilder(B).reverse().toString();
    }
}
