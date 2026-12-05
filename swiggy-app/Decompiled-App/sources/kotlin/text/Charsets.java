package kotlin.text;

import java.nio.charset.Charset;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/text/Charsets;", "", "Ljava/nio/charset/Charset;", "UTF_8", "Ljava/nio/charset/Charset;", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Charsets {

    @NotNull
    public static final Charset UTF_8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Charsets f87533a = new Charsets();
    public static final Charset b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f87534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f87535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f87536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile Charset f87537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile Charset f87538g;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        charsetForName.getClass();
        UTF_8 = charsetForName;
        Charset.forName("UTF-16").getClass();
        Charset charsetForName2 = Charset.forName("UTF-16BE");
        charsetForName2.getClass();
        b = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16LE");
        charsetForName3.getClass();
        f87534c = charsetForName3;
        Charset charsetForName4 = Charset.forName("US-ASCII");
        charsetForName4.getClass();
        f87535d = charsetForName4;
        Charset charsetForName5 = Charset.forName("ISO-8859-1");
        charsetForName5.getClass();
        f87536e = charsetForName5;
    }
}
