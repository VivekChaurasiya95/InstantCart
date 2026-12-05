package io.ktor.http;

import io.ktor.utils.io.DefaultJvmSerializerReplacement;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.io.IOUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00062\u00060\u0001j\u0002`\u0002:\u0001\u0007J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lio/ktor/http/Url;", "Ljava/io/Serializable;", "Lio/ktor/utils/io/JvmSerializable;", "", "writeReplace", "()Ljava/lang/Object;", "Companion", "io/ktor/http/b0", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g(with = c0.class)
public final class Url implements Serializable {

    @NotNull
    public static final b0 Companion = new b0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86107a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f86108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f86109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f86110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f86111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final URLProtocol f86112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final URLProtocol f86113h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f86114i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f86115j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f86116k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f86117l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f86118m;
    public final Lazy n;

    public Url(URLProtocol uRLProtocol, String str, int i2, ArrayList arrayList, w wVar, String str2, String str3, String str4, String str5) {
        str.getClass();
        wVar.getClass();
        str2.getClass();
        this.f86107a = str;
        this.b = i2;
        this.f86108c = str3;
        this.f86109d = str4;
        this.f86110e = str5;
        if (i2 < 0 || i2 >= 65536) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.i(i2, "Port must be between 0 and 65535, or 0 if not set. Provided: "));
            throw null;
        }
        this.f86111f = LazyKt.lazy(new com.moengage.core.internal.data.reports.j(5, arrayList));
        this.f86112g = uRLProtocol;
        this.f86113h = uRLProtocol == null ? URLProtocol.f86104c : uRLProtocol;
        this.f86114i = LazyKt.lazy(new in.swiggy.dls.componentkit.searchbar.hint.c(15, arrayList, this));
        final int i3 = 0;
        this.f86115j = LazyKt.lazy(new Function0(this) { // from class: io.ktor.http.a0
            public final /* synthetic */ Url b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                Url url = this.b;
                switch (i4) {
                    case 0:
                        String str6 = url.f86110e;
                        int iQ = StringsKt.Q(str6, '?', 0, 6) + 1;
                        if (iQ == 0) {
                            return "";
                        }
                        int iQ2 = StringsKt.Q(str6, '#', iQ, 4);
                        return iQ2 == -1 ? str6.substring(iQ) : str6.substring(iQ, iQ2);
                    case 1:
                        String str7 = url.f86110e;
                        int iQ3 = StringsKt.Q(str7, IOUtils.DIR_SEPARATOR_UNIX, url.f86113h.f86106a.length() + 3, 4);
                        if (iQ3 == -1) {
                            return "";
                        }
                        int iQ4 = StringsKt.Q(str7, '#', iQ3, 4);
                        return iQ4 == -1 ? str7.substring(iQ3) : str7.substring(iQ3, iQ4);
                    case 2:
                        String str8 = url.f86110e;
                        String str9 = url.f86108c;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        int length = url.f86113h.f86106a.length() + 3;
                        return str8.substring(length, StringsKt__StringsKt.z(str8, new char[]{':', '@'}, length, false));
                    case 3:
                        String str10 = url.f86110e;
                        String str11 = url.f86109d;
                        if (str11 == null) {
                            return null;
                        }
                        return str11.length() == 0 ? "" : str10.substring(StringsKt.Q(str10, ':', url.f86113h.f86106a.length() + 3, 4) + 1, StringsKt.Q(str10, '@', 0, 6));
                    default:
                        String str12 = url.f86110e;
                        int iQ5 = StringsKt.Q(str12, '#', 0, 6) + 1;
                        return iQ5 == 0 ? "" : str12.substring(iQ5);
                }
            }
        });
        final int i4 = 1;
        this.f86116k = LazyKt.lazy(new Function0(this) { // from class: io.ktor.http.a0
            public final /* synthetic */ Url b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                Url url = this.b;
                switch (i5) {
                    case 0:
                        String str6 = url.f86110e;
                        int iQ = StringsKt.Q(str6, '?', 0, 6) + 1;
                        if (iQ == 0) {
                            return "";
                        }
                        int iQ2 = StringsKt.Q(str6, '#', iQ, 4);
                        return iQ2 == -1 ? str6.substring(iQ) : str6.substring(iQ, iQ2);
                    case 1:
                        String str7 = url.f86110e;
                        int iQ3 = StringsKt.Q(str7, IOUtils.DIR_SEPARATOR_UNIX, url.f86113h.f86106a.length() + 3, 4);
                        if (iQ3 == -1) {
                            return "";
                        }
                        int iQ4 = StringsKt.Q(str7, '#', iQ3, 4);
                        return iQ4 == -1 ? str7.substring(iQ3) : str7.substring(iQ3, iQ4);
                    case 2:
                        String str8 = url.f86110e;
                        String str9 = url.f86108c;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        int length = url.f86113h.f86106a.length() + 3;
                        return str8.substring(length, StringsKt__StringsKt.z(str8, new char[]{':', '@'}, length, false));
                    case 3:
                        String str10 = url.f86110e;
                        String str11 = url.f86109d;
                        if (str11 == null) {
                            return null;
                        }
                        return str11.length() == 0 ? "" : str10.substring(StringsKt.Q(str10, ':', url.f86113h.f86106a.length() + 3, 4) + 1, StringsKt.Q(str10, '@', 0, 6));
                    default:
                        String str12 = url.f86110e;
                        int iQ5 = StringsKt.Q(str12, '#', 0, 6) + 1;
                        return iQ5 == 0 ? "" : str12.substring(iQ5);
                }
            }
        });
        final int i5 = 2;
        this.f86117l = LazyKt.lazy(new Function0(this) { // from class: io.ktor.http.a0
            public final /* synthetic */ Url b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                Url url = this.b;
                switch (i6) {
                    case 0:
                        String str6 = url.f86110e;
                        int iQ = StringsKt.Q(str6, '?', 0, 6) + 1;
                        if (iQ == 0) {
                            return "";
                        }
                        int iQ2 = StringsKt.Q(str6, '#', iQ, 4);
                        return iQ2 == -1 ? str6.substring(iQ) : str6.substring(iQ, iQ2);
                    case 1:
                        String str7 = url.f86110e;
                        int iQ3 = StringsKt.Q(str7, IOUtils.DIR_SEPARATOR_UNIX, url.f86113h.f86106a.length() + 3, 4);
                        if (iQ3 == -1) {
                            return "";
                        }
                        int iQ4 = StringsKt.Q(str7, '#', iQ3, 4);
                        return iQ4 == -1 ? str7.substring(iQ3) : str7.substring(iQ3, iQ4);
                    case 2:
                        String str8 = url.f86110e;
                        String str9 = url.f86108c;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        int length = url.f86113h.f86106a.length() + 3;
                        return str8.substring(length, StringsKt__StringsKt.z(str8, new char[]{':', '@'}, length, false));
                    case 3:
                        String str10 = url.f86110e;
                        String str11 = url.f86109d;
                        if (str11 == null) {
                            return null;
                        }
                        return str11.length() == 0 ? "" : str10.substring(StringsKt.Q(str10, ':', url.f86113h.f86106a.length() + 3, 4) + 1, StringsKt.Q(str10, '@', 0, 6));
                    default:
                        String str12 = url.f86110e;
                        int iQ5 = StringsKt.Q(str12, '#', 0, 6) + 1;
                        return iQ5 == 0 ? "" : str12.substring(iQ5);
                }
            }
        });
        final int i6 = 3;
        this.f86118m = LazyKt.lazy(new Function0(this) { // from class: io.ktor.http.a0
            public final /* synthetic */ Url b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                Url url = this.b;
                switch (i7) {
                    case 0:
                        String str6 = url.f86110e;
                        int iQ = StringsKt.Q(str6, '?', 0, 6) + 1;
                        if (iQ == 0) {
                            return "";
                        }
                        int iQ2 = StringsKt.Q(str6, '#', iQ, 4);
                        return iQ2 == -1 ? str6.substring(iQ) : str6.substring(iQ, iQ2);
                    case 1:
                        String str7 = url.f86110e;
                        int iQ3 = StringsKt.Q(str7, IOUtils.DIR_SEPARATOR_UNIX, url.f86113h.f86106a.length() + 3, 4);
                        if (iQ3 == -1) {
                            return "";
                        }
                        int iQ4 = StringsKt.Q(str7, '#', iQ3, 4);
                        return iQ4 == -1 ? str7.substring(iQ3) : str7.substring(iQ3, iQ4);
                    case 2:
                        String str8 = url.f86110e;
                        String str9 = url.f86108c;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        int length = url.f86113h.f86106a.length() + 3;
                        return str8.substring(length, StringsKt__StringsKt.z(str8, new char[]{':', '@'}, length, false));
                    case 3:
                        String str10 = url.f86110e;
                        String str11 = url.f86109d;
                        if (str11 == null) {
                            return null;
                        }
                        return str11.length() == 0 ? "" : str10.substring(StringsKt.Q(str10, ':', url.f86113h.f86106a.length() + 3, 4) + 1, StringsKt.Q(str10, '@', 0, 6));
                    default:
                        String str12 = url.f86110e;
                        int iQ5 = StringsKt.Q(str12, '#', 0, 6) + 1;
                        return iQ5 == 0 ? "" : str12.substring(iQ5);
                }
            }
        });
        final int i7 = 4;
        this.n = LazyKt.lazy(new Function0(this) { // from class: io.ktor.http.a0
            public final /* synthetic */ Url b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                Url url = this.b;
                switch (i8) {
                    case 0:
                        String str6 = url.f86110e;
                        int iQ = StringsKt.Q(str6, '?', 0, 6) + 1;
                        if (iQ == 0) {
                            return "";
                        }
                        int iQ2 = StringsKt.Q(str6, '#', iQ, 4);
                        return iQ2 == -1 ? str6.substring(iQ) : str6.substring(iQ, iQ2);
                    case 1:
                        String str7 = url.f86110e;
                        int iQ3 = StringsKt.Q(str7, IOUtils.DIR_SEPARATOR_UNIX, url.f86113h.f86106a.length() + 3, 4);
                        if (iQ3 == -1) {
                            return "";
                        }
                        int iQ4 = StringsKt.Q(str7, '#', iQ3, 4);
                        return iQ4 == -1 ? str7.substring(iQ3) : str7.substring(iQ3, iQ4);
                    case 2:
                        String str8 = url.f86110e;
                        String str9 = url.f86108c;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        int length = url.f86113h.f86106a.length() + 3;
                        return str8.substring(length, StringsKt__StringsKt.z(str8, new char[]{':', '@'}, length, false));
                    case 3:
                        String str10 = url.f86110e;
                        String str11 = url.f86109d;
                        if (str11 == null) {
                            return null;
                        }
                        return str11.length() == 0 ? "" : str10.substring(StringsKt.Q(str10, ':', url.f86113h.f86106a.length() + 3, 4) + 1, StringsKt.Q(str10, '@', 0, 6));
                    default:
                        String str12 = url.f86110e;
                        int iQ5 = StringsKt.Q(str12, '#', 0, 6) + 1;
                        return iQ5 == 0 ? "" : str12.substring(iQ5);
                }
            }
        });
    }

    private final Object writeReplace() {
        DefaultJvmSerializerReplacement defaultJvmSerializerReplacement = new DefaultJvmSerializerReplacement();
        defaultJvmSerializerReplacement.f86378a = UrlJvmSerializer.f86119a;
        defaultJvmSerializerReplacement.b = this;
        return defaultJvmSerializerReplacement;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Url.class != obj.getClass()) {
            return false;
        }
        return this.f86110e.equals(((Url) obj).f86110e);
    }

    public final int hashCode() {
        return this.f86110e.hashCode();
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public final String getF86110e() {
        return this.f86110e;
    }
}
