package in.swiggy.android.widget.dish.compose.factory;

import android.content.Context;
import android.util.CloseGuard;
import com.google.android.exoplayer2.q;
import com.google.android.exoplayer2.r;
import in.swiggy.android.widget.instamart.item.component.d1;
import java.io.IOException;
import java.io.InvalidObjectException;
import kotlin.jvm.functions.Function1;
import org.apache.commons.io.FilenameUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements io.reactivex.functions.b, in.swiggy.android.commonsui.exoplayerpool.a, in.swiggy.android.widget.instamart.item.kit.interfaces.b, com.airbnb.lottie.value.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70770a;

    public /* synthetic */ d(int i2) {
        this.f70770a = i2;
    }

    public static /* bridge */ /* synthetic */ CloseGuard b(Object obj) {
        return (CloseGuard) obj;
    }

    public static /* synthetic */ void c(int i2, String str) throws InvalidObjectException {
        throw new InvalidObjectException(str + i2 + FilenameUtils.EXTENSION_SEPARATOR);
    }

    public static /* synthetic */ void d(Object obj, Object obj2, String str, int i2) {
        throw new IllegalStateException(str + i2 + obj + obj2);
    }

    public static /* synthetic */ void f(Object obj, String str, Object obj2) throws IOException {
        throw new IOException(str + obj + obj2);
    }

    public static /* synthetic */ void g(String str, int i2, int i3, Object obj) {
        throw new IllegalArgumentException((str + i2 + obj + i3 + ')').toString());
    }

    public static /* synthetic */ void h(Object obj, String str, Object obj2) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.a
    public r a(Context context) {
        context.getClass();
        return new q(context, new d1(context)).a();
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        switch (this.f70770a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
            case 6:
            default:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                break;
            case 20:
                break;
            case 21:
                break;
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.interfaces.b
    public void cancel() {
    }

    @Override // com.airbnb.lottie.value.d
    public Object e(com.airbnb.lottie.value.b bVar) {
        return 0;
    }

    public /* synthetic */ d(int i2, Function1 function1) {
        this.f70770a = i2;
    }
}
