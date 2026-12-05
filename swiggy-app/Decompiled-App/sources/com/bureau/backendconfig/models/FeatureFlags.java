package com.bureau.backendconfig.models;

import androidx.annotation.Keep;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\b\u0007\u0018\u00002\u00020\u0001B±\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\b\b\u0002\u0010 \u001a\u00020!\u0012\b\b\u0002\u0010\"\u001a\u00020#¢\u0006\u0002\u0010$R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lcom/bureau/backendconfig/models/FeatureFlags;", "", "cdri", "Lcom/bureau/backendconfig/models/Cdri;", "imldth", "Lcom/bureau/backendconfig/models/Imldth;", "ixbp", "Lcom/bureau/backendconfig/models/Ixbp;", "sc", "Lcom/bureau/backendconfig/models/Sc;", "skist", "Lcom/bureau/backendconfig/models/Skist;", "msp", "Lcom/bureau/backendconfig/models/Msp;", "spr", "Lcom/bureau/backendconfig/models/Spr;", "sa", "Lcom/bureau/backendconfig/models/Sa;", "ntz", "Lcom/bureau/backendconfig/models/Ntz;", "gpu", "Lcom/bureau/backendconfig/models/Gpu;", "ibe", "Lcom/bureau/backendconfig/models/Ibe;", "iadce", "Lcom/bureau/backendconfig/models/Iadce;", "igdce", "Lcom/bureau/backendconfig/models/Igdce;", "ialdce", "Lcom/bureau/backendconfig/models/Ialdce;", "sks", "Lcom/bureau/backendconfig/models/Sks;", "igfpid", "Lcom/bureau/backendconfig/models/Igfpid;", "itsH", "Lcom/bureau/backendconfig/models/ItsH;", "(Lcom/bureau/backendconfig/models/Cdri;Lcom/bureau/backendconfig/models/Imldth;Lcom/bureau/backendconfig/models/Ixbp;Lcom/bureau/backendconfig/models/Sc;Lcom/bureau/backendconfig/models/Skist;Lcom/bureau/backendconfig/models/Msp;Lcom/bureau/backendconfig/models/Spr;Lcom/bureau/backendconfig/models/Sa;Lcom/bureau/backendconfig/models/Ntz;Lcom/bureau/backendconfig/models/Gpu;Lcom/bureau/backendconfig/models/Ibe;Lcom/bureau/backendconfig/models/Iadce;Lcom/bureau/backendconfig/models/Igdce;Lcom/bureau/backendconfig/models/Ialdce;Lcom/bureau/backendconfig/models/Sks;Lcom/bureau/backendconfig/models/Igfpid;Lcom/bureau/backendconfig/models/ItsH;)V", "getCdri", "()Lcom/bureau/backendconfig/models/Cdri;", "getGpu", "()Lcom/bureau/backendconfig/models/Gpu;", "getIadce", "()Lcom/bureau/backendconfig/models/Iadce;", "getIaldce", "()Lcom/bureau/backendconfig/models/Ialdce;", "getIbe", "()Lcom/bureau/backendconfig/models/Ibe;", "getIgdce", "()Lcom/bureau/backendconfig/models/Igdce;", "getIgfpid", "()Lcom/bureau/backendconfig/models/Igfpid;", "getImldth", "()Lcom/bureau/backendconfig/models/Imldth;", "getItsH", "()Lcom/bureau/backendconfig/models/ItsH;", "getIxbp", "()Lcom/bureau/backendconfig/models/Ixbp;", "getMsp", "()Lcom/bureau/backendconfig/models/Msp;", "getNtz", "()Lcom/bureau/backendconfig/models/Ntz;", "getSa", "()Lcom/bureau/backendconfig/models/Sa;", "getSc", "()Lcom/bureau/backendconfig/models/Sc;", "getSkist", "()Lcom/bureau/backendconfig/models/Skist;", "getSks", "()Lcom/bureau/backendconfig/models/Sks;", "getSpr", "()Lcom/bureau/backendconfig/models/Spr;", "backendconfig_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FeatureFlags {

    @NotNull
    private final Cdri cdri;

    @NotNull
    private final Gpu gpu;

    @NotNull
    private final Iadce iadce;

    @NotNull
    private final Ialdce ialdce;

    @NotNull
    private final Ibe ibe;

    @NotNull
    private final Igdce igdce;

    @NotNull
    private final Igfpid igfpid;

    @NotNull
    private final Imldth imldth;

    @NotNull
    private final ItsH itsH;

    @NotNull
    private final Ixbp ixbp;

    @NotNull
    private final Msp msp;

    @NotNull
    private final Ntz ntz;

    @NotNull
    private final Sa sa;

    @NotNull
    private final Sc sc;

    @NotNull
    private final Skist skist;
    private final Sks sks;

    @NotNull
    private final Spr spr;

    public FeatureFlags(Cdri cdri, Imldth imldth, Ixbp ixbp, Sc sc, Skist skist, Msp msp, Spr spr, Sa sa, Ntz ntz, Gpu gpu, Ibe ibe, Iadce iadce, Igdce igdce, Ialdce ialdce, Sks sks, Igfpid igfpid, ItsH itsH, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z;
        Sks sks2;
        ItsH itsH2;
        Igfpid igfpid2;
        Cdri cdri2 = (i2 & 1) != 0 ? new Cdri(false) : cdri;
        Imldth imldth2 = (i2 & 2) != 0 ? new Imldth(false) : imldth;
        Ixbp ixbp2 = (i2 & 4) != 0 ? new Ixbp(false) : ixbp;
        Sc sc2 = (i2 & 8) != 0 ? new Sc(false) : sc;
        Skist skist2 = (i2 & 16) != 0 ? new Skist(false) : skist;
        Msp msp2 = (i2 & 32) != 0 ? new Msp(true) : msp;
        Spr spr2 = (i2 & 64) != 0 ? new Spr(new M(EmptyList.f87280a), false) : spr;
        Sa sa2 = (i2 & 128) != 0 ? new Sa(false, new M(EmptyList.f87280a)) : sa;
        Ntz ntz2 = (i2 & 256) != 0 ? new Ntz(false) : ntz;
        Gpu gpu2 = (i2 & 512) != 0 ? new Gpu(false) : gpu;
        Ibe ibe2 = (i2 & 1024) != 0 ? new Ibe(false) : ibe;
        Iadce iadce2 = (i2 & Barcode.FORMAT_PDF417) != 0 ? new Iadce(false) : iadce;
        Igdce igdce2 = (i2 & 4096) != 0 ? new Igdce(false) : igdce;
        Ialdce ialdce2 = (i2 & 8192) != 0 ? new Ialdce(false) : ialdce;
        if ((i2 & 16384) != 0) {
            z = false;
            sks2 = new Sks(false);
        } else {
            z = false;
            sks2 = sks;
        }
        Cdri cdri3 = cdri2;
        Igfpid igfpid3 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? new Igfpid(z) : igfpid;
        if ((i2 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
            igfpid2 = igfpid3;
            itsH2 = new ItsH(z);
        } else {
            itsH2 = itsH;
            igfpid2 = igfpid3;
        }
        this(cdri3, imldth2, ixbp2, sc2, skist2, msp2, spr2, sa2, ntz2, gpu2, ibe2, iadce2, igdce2, ialdce2, sks2, igfpid2, itsH2);
    }

    @NotNull
    public final Cdri getCdri() {
        return this.cdri;
    }

    @NotNull
    public final Gpu getGpu() {
        return this.gpu;
    }

    @NotNull
    public final Iadce getIadce() {
        return this.iadce;
    }

    @NotNull
    public final Ialdce getIaldce() {
        return this.ialdce;
    }

    @NotNull
    public final Ibe getIbe() {
        return this.ibe;
    }

    @NotNull
    public final Igdce getIgdce() {
        return this.igdce;
    }

    @NotNull
    public final Igfpid getIgfpid() {
        return this.igfpid;
    }

    @NotNull
    public final Imldth getImldth() {
        return this.imldth;
    }

    @NotNull
    public final ItsH getItsH() {
        return this.itsH;
    }

    @NotNull
    public final Ixbp getIxbp() {
        return this.ixbp;
    }

    @NotNull
    public final Msp getMsp() {
        return this.msp;
    }

    @NotNull
    public final Ntz getNtz() {
        return this.ntz;
    }

    @NotNull
    public final Sa getSa() {
        return this.sa;
    }

    @NotNull
    public final Sc getSc() {
        return this.sc;
    }

    @NotNull
    public final Skist getSkist() {
        return this.skist;
    }

    public final Sks getSks() {
        return this.sks;
    }

    @NotNull
    public final Spr getSpr() {
        return this.spr;
    }

    public FeatureFlags(@NotNull Cdri cdri, @NotNull Imldth imldth, @NotNull Ixbp ixbp, @NotNull Sc sc, @NotNull Skist skist, @NotNull Msp msp, @NotNull Spr spr, @NotNull Sa sa, @NotNull Ntz ntz, @NotNull Gpu gpu, @NotNull Ibe ibe, @NotNull Iadce iadce, @NotNull Igdce igdce, @NotNull Ialdce ialdce, Sks sks, @NotNull Igfpid igfpid, @NotNull ItsH itsH) {
        cdri.getClass();
        imldth.getClass();
        ixbp.getClass();
        sc.getClass();
        skist.getClass();
        msp.getClass();
        spr.getClass();
        sa.getClass();
        ntz.getClass();
        gpu.getClass();
        ibe.getClass();
        iadce.getClass();
        igdce.getClass();
        ialdce.getClass();
        igfpid.getClass();
        itsH.getClass();
        this.cdri = cdri;
        this.imldth = imldth;
        this.ixbp = ixbp;
        this.sc = sc;
        this.skist = skist;
        this.msp = msp;
        this.spr = spr;
        this.sa = sa;
        this.ntz = ntz;
        this.gpu = gpu;
        this.ibe = ibe;
        this.iadce = iadce;
        this.igdce = igdce;
        this.ialdce = ialdce;
        this.sks = sks;
        this.igfpid = igfpid;
        this.itsH = itsH;
    }

    public FeatureFlags() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }
}
