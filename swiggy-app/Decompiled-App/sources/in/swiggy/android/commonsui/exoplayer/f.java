package in.swiggy.android.commonsui.exoplayer;

import android.media.MediaCodec;
import android.net.Uri;
import com.facebook.appevents.j;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.source.j0;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.utils.imageutil.g;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Set f32243i = x.U(new Integer[]{4001, 4003, 4004, 4005});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f32244a;
    public final Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f32245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f32246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f32247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f32248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f32249g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashSet f32250h;

    public f(final r rVar, Function2 function2) {
        final int i2 = 0;
        Function0 function0 = new Function0() { // from class: in.swiggy.android.commonsui.exoplayer.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                v0 v0Var;
                Uri uri;
                Object obj;
                int i3 = i2;
                String string = null;
                r rVar2 = rVar;
                switch (i3) {
                    case 0:
                        x0 x0VarI = rVar2.i();
                        if (x0VarI != null && (v0Var = x0VarI.b) != null && (uri = v0Var.f19772a) != null) {
                            string = uri.toString();
                        }
                        return string == null ? "" : string;
                    default:
                        x0 x0VarI2 = rVar2.i();
                        if (x0VarI2 != null) {
                            String str = x0VarI2.f19913a;
                            if (StringsKt.T(str)) {
                                v0 v0Var2 = x0VarI2.b;
                                if (v0Var2 != null && (obj = v0Var2.f19776f) != null) {
                                    string = obj.toString();
                                }
                                if (string == null) {
                                    string = "";
                                }
                            } else {
                                string = str;
                            }
                        }
                        return string == null ? "" : string;
                }
            }
        };
        final int i3 = 1;
        Function0 function1 = new Function0() { // from class: in.swiggy.android.commonsui.exoplayer.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                v0 v0Var;
                Uri uri;
                Object obj;
                int i4 = i3;
                String string = null;
                r rVar2 = rVar;
                switch (i4) {
                    case 0:
                        x0 x0VarI = rVar2.i();
                        if (x0VarI != null && (v0Var = x0VarI.b) != null && (uri = v0Var.f19772a) != null) {
                            string = uri.toString();
                        }
                        return string == null ? "" : string;
                    default:
                        x0 x0VarI2 = rVar2.i();
                        if (x0VarI2 != null) {
                            String str = x0VarI2.f19913a;
                            if (StringsKt.T(str)) {
                                v0 v0Var2 = x0VarI2.b;
                                if (v0Var2 != null && (obj = v0Var2.f19776f) != null) {
                                    string = obj.toString();
                                }
                                if (string == null) {
                                    string = "";
                                }
                            } else {
                                string = str;
                            }
                        }
                        return string == null ? "" : string;
                }
            }
        };
        Vp9FallbackController$3 vp9FallbackController$3 = new Vp9FallbackController$3(0, g.f31990a, g.class, "isFallbackToMp4Enabled", "isFallbackToMp4Enabled()Z", 0);
        rVar.getClass();
        this.f32244a = rVar;
        this.b = function2;
        this.f32245c = a.f32227a;
        this.f32246d = function0;
        this.f32247e = function1;
        this.f32248f = vp9FallbackController$3;
        this.f32250h = new LinkedHashSet();
    }

    public final void a() {
        d dVar = this.f32249g;
        if (dVar != null) {
            b(dVar, false);
        }
        this.f32249g = null;
        this.f32250h.clear();
    }

    public final void b(d dVar, boolean z) {
        String str = dVar.f32229a;
        String str2 = dVar.b;
        int i2 = dVar.f32231d;
        String str3 = dVar.f32232e;
        String str4 = dVar.f32233f;
        this.f32245c.getClass();
        j.H("video_error_nr", p0.i(new Pair("video_error_nr_error_code", String.valueOf(i2)), new Pair("video_error_nr_error_code_name", str3), new Pair("video_error_nr_error_message", str4), new Pair("video_error_nr_video_id", str), new Pair("video_error_nr_video_url", str2), new Pair("video_error_video_param_xp", g.f31992d), new Pair("fallback_attempted", Boolean.TRUE), new Pair("recovered_by_mp4", Boolean.valueOf(z))));
    }

    public final void c() {
        d dVar = this.f32249g;
        if (dVar == null) {
            return;
        }
        String str = dVar.b;
        boolean zE = Intrinsics.e((String) this.f32246d.invoke(), dVar.f32230c);
        LinkedHashSet linkedHashSet = this.f32250h;
        if (zE) {
            b(dVar, true);
            this.f32249g = null;
            linkedHashSet.remove(str);
        } else {
            b(dVar, false);
            this.f32249g = null;
            linkedHashSet.remove(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0076  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00df  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:7:0x002e  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fe A[SYNTHETIC] */
    public final boolean d(PlaybackException playbackException) {
        String str;
        int i2;
        ArrayList arrayList;
        boolean z;
        String strB0;
        MediaCodec.CodecException codecException;
        e eVar;
        boolean zX;
        List listSplit$default;
        ArrayList arrayList2;
        StringBuilder sb;
        String str2;
        playbackException.getClass();
        int i3 = playbackException.f16843a;
        d dVar = this.f32249g;
        LinkedHashSet linkedHashSet = this.f32250h;
        Function0 function0 = this.f32246d;
        boolean z2 = false;
        if (dVar != null) {
            String str3 = (String) function0.invoke();
            b(dVar, false);
            this.f32249g = null;
            linkedHashSet.remove(dVar.b);
            if (!Intrinsics.e(str3, dVar.f32230c)) {
                if (((Boolean) this.f32248f.invoke()).booleanValue()) {
                    str = (String) function0.invoke();
                    if (StringsKt.K(str, "f_webm", false) && f32243i.contains(Integer.valueOf(i3))) {
                        g gVar = g.f31990a;
                        i2 = 6;
                        List<String> listSplit$default2 = StringsKt__StringsKt.split$default(str, new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null);
                        arrayList = new ArrayList();
                        for (String string : listSplit$default2) {
                            zX = kotlin.text.x.x(string, "tr:", z2);
                            listSplit$default = StringsKt__StringsKt.split$default(StringsKt.X(string, "tr:"), new String[]{","}, false, z2 ? 1 : 0, i2, null);
                            arrayList2 = new ArrayList();
                            for (Object obj : listSplit$default) {
                                boolean z3 = z2;
                                str2 = (String) obj;
                                if (Intrinsics.e(str2, "f_webm") && !Intrinsics.e(str2, "n-vf_webm")) {
                                    arrayList2.add(obj);
                                }
                                z2 = z3 ? 1 : 0;
                            }
                            boolean z4 = z2;
                            if (arrayList2.size() != listSplit$default.size()) {
                                if (arrayList2.isEmpty()) {
                                    string = null;
                                } else {
                                    sb = new StringBuilder();
                                    if (zX) {
                                        sb.append("tr:");
                                    }
                                    sb.append(CollectionsKt.b0(arrayList2, ",", null, null, null, 62));
                                    string = sb.toString();
                                }
                            }
                            if (string != null) {
                                arrayList.add(string);
                            }
                            z2 = z4 ? 1 : 0;
                            i2 = 6;
                        }
                        z = z2 ? 1 : 0;
                        strB0 = CollectionsKt.b0(arrayList, RemoteSettings.FORWARD_SLASH_STRING, null, null, null, 62);
                        if (!strB0.equals(str) || !linkedHashSet.add(str)) {
                            return z;
                        }
                        r rVar = this.f32244a;
                        int iE0 = rVar.e0();
                        if (iE0 == -1) {
                            linkedHashSet.remove(str);
                            return z;
                        }
                        CharSequence charSequence = (CharSequence) this.f32247e.invoke();
                        boolean zT = StringsKt.T(charSequence);
                        CharSequence charSequenceK0 = charSequence;
                        if (zT) {
                            charSequenceK0 = StringsKt.k0(IOUtils.DIR_SEPARATOR_UNIX, str, str);
                        }
                        String str4 = (String) charSequenceK0;
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        Throwable cause = playbackException;
                        while (true) {
                            if (cause == null || !linkedHashSet2.add(cause)) {
                                codecException = null;
                                break;
                            }
                            if (cause instanceof MediaCodec.CodecException) {
                                codecException = (MediaCodec.CodecException) cause;
                                break;
                            }
                            cause = cause.getCause();
                        }
                        if (codecException == null) {
                            String strA = playbackException.a();
                            String message = playbackException.getMessage();
                            eVar = new e(i3, strA, message != null ? message : "");
                        } else {
                            int errorCode = codecException.getErrorCode();
                            String strA2 = playbackException.a();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("codec_diagnostic_info=" + codecException.getDiagnosticInfo());
                            sb2.append(" codec_is_transient=" + codecException.isTransient());
                            sb2.append(" codec_is_recoverable=" + codecException.isRecoverable());
                            sb2.append(" exoplayer_error_code=" + i3);
                            sb2.append(" exoplayer_error_code_name=".concat(playbackException.a()));
                            String message2 = playbackException.getMessage();
                            sb2.append(" exoplayer_error_message=".concat(message2 != null ? message2 : ""));
                            eVar = new e(errorCode, strA2, sb2.toString());
                        }
                        d dVar2 = new d(eVar.f32241a, str4, str, strB0, eVar.b, eVar.f32242c);
                        this.f32249g = dVar2;
                        try {
                            long jQ0 = rVar.q0();
                            if (jQ0 < 0) {
                                jQ0 = 0;
                            }
                            boolean zH = rVar.H();
                            j0 j0Var = (j0) this.b.invoke(strB0, str4);
                            rVar.p(iE0);
                            rVar.o(iE0, j0Var);
                            rVar.F(iE0, jQ0);
                            rVar.b();
                            rVar.v(zH);
                            return true;
                        } catch (RuntimeException unused) {
                            b(dVar2, z);
                            this.f32249g = null;
                            linkedHashSet.remove(dVar2.b);
                            return z;
                        }
                    }
                }
            }
        } else if (((Boolean) this.f32248f.invoke()).booleanValue()) {
            str = (String) function0.invoke();
            if (StringsKt.K(str, "f_webm", false)) {
                g gVar2 = g.f31990a;
                i2 = 6;
                List<String> listSplit$default3 = StringsKt__StringsKt.split$default(str, new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null);
                arrayList = new ArrayList();
                while (r5.hasNext()) {
                    zX = kotlin.text.x.x(string, "tr:", z2);
                    listSplit$default = StringsKt__StringsKt.split$default(StringsKt.X(string, "tr:"), new String[]{","}, false, z2 ? 1 : 0, i2, null);
                    arrayList2 = new ArrayList();
                    while (r15.hasNext()) {
                        boolean z5 = z2;
                        str2 = (String) obj;
                        if (Intrinsics.e(str2, "f_webm")) {
                        }
                        z2 = z5 ? 1 : 0;
                    }
                    boolean z6 = z2;
                    if (arrayList2.size() != listSplit$default.size()) {
                        if (arrayList2.isEmpty()) {
                            string = null;
                        } else {
                            sb = new StringBuilder();
                            if (zX) {
                                sb.append("tr:");
                            }
                            sb.append(CollectionsKt.b0(arrayList2, ",", null, null, null, 62));
                            string = sb.toString();
                        }
                    }
                    if (string != null) {
                        arrayList.add(string);
                    }
                    z2 = z6 ? 1 : 0;
                    i2 = 6;
                }
                z = z2 ? 1 : 0;
                strB0 = CollectionsKt.b0(arrayList, RemoteSettings.FORWARD_SLASH_STRING, null, null, null, 62);
                if (!strB0.equals(str)) {
                }
                return z;
            }
        }
        return false;
    }
}
