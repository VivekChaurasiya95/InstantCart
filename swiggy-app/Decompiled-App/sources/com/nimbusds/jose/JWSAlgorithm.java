package com.nimbusds.jose;

/* JADX INFO: loaded from: classes4.dex */
public final class JWSAlgorithm extends Algorithm {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JWSAlgorithm f24975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final JWSAlgorithm f24976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final JWSAlgorithm f24977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JWSAlgorithm f24978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final JWSAlgorithm f24979g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final JWSAlgorithm f24980h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final JWSAlgorithm f24981i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final JWSAlgorithm f24982j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final JWSAlgorithm f24983k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final JWSAlgorithm f24984l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final JWSAlgorithm f24985m;
    public static final JWSAlgorithm n;
    public static final JWSAlgorithm o;
    public static final JWSAlgorithm p;
    private static final long serialVersionUID = 1;

    static {
        Requirement requirement = Requirement.REQUIRED;
        f24975c = new JWSAlgorithm("HS256");
        f24976d = new JWSAlgorithm("HS384");
        f24977e = new JWSAlgorithm("HS512");
        f24978f = new JWSAlgorithm("RS256");
        f24979g = new JWSAlgorithm("RS384");
        f24980h = new JWSAlgorithm("RS512");
        f24981i = new JWSAlgorithm("ES256");
        f24982j = new JWSAlgorithm("ES256K");
        f24983k = new JWSAlgorithm("ES384");
        f24984l = new JWSAlgorithm("ES512");
        f24985m = new JWSAlgorithm("PS256");
        n = new JWSAlgorithm("PS384");
        o = new JWSAlgorithm("PS512");
        p = new JWSAlgorithm("EdDSA");
    }
}
