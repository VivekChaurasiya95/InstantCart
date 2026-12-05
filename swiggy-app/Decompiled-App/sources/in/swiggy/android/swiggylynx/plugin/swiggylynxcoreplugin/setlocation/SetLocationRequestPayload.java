package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.setlocation;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.lynx.model.request.f;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/setlocation/SetLocationRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class SetLocationRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f65817a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f65822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f65823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f65824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f65825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f65826k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f65827l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f65828m;
    public final int n;
    public final int o;
    public final Integer p;
    public final String q;
    public final String r;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/setlocation/SetLocationRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/setlocation/SetLocationRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "", "ADDRESS_TYPE_SAVED_ADDRESS", "Ljava/lang/String;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return SetLocationRequestPayload$$serializer.INSTANCE;
        }
    }

    public SetLocationRequestPayload(int i2, double d2, double d3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i3, String str9, String str10, int i4, int i5, Integer num, String str11, String str12) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, SetLocationRequestPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65817a = d2;
        this.b = d3;
        this.f65818c = str;
        this.f65819d = str2;
        this.f65820e = str3;
        if ((i2 & 32) == 0) {
            this.f65821f = null;
        } else {
            this.f65821f = str4;
        }
        if ((i2 & 64) == 0) {
            this.f65822g = null;
        } else {
            this.f65822g = str5;
        }
        if ((i2 & 128) == 0) {
            this.f65823h = null;
        } else {
            this.f65823h = str6;
        }
        if ((i2 & 256) == 0) {
            this.f65824i = null;
        } else {
            this.f65824i = str7;
        }
        if ((i2 & 512) == 0) {
            this.f65825j = null;
        } else {
            this.f65825j = str8;
        }
        if ((i2 & 1024) == 0) {
            this.f65826k = 0;
        } else {
            this.f65826k = i3;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f65827l = null;
        } else {
            this.f65827l = str9;
        }
        if ((i2 & 4096) == 0) {
            this.f65828m = null;
        } else {
            this.f65828m = str10;
        }
        if ((i2 & 8192) == 0) {
            this.n = 0;
        } else {
            this.n = i4;
        }
        if ((i2 & 16384) == 0) {
            this.o = 0;
        } else {
            this.o = i5;
        }
        if ((32768 & i2) == 0) {
            this.p = null;
        } else {
            this.p = num;
        }
        if ((65536 & i2) == 0) {
            this.q = null;
        } else {
            this.q = str11;
        }
        this.r = (i2 & 131072) == 0 ? "" : str12;
    }
}
