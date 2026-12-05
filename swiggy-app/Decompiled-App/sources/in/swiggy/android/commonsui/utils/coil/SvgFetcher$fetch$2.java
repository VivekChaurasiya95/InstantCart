package in.swiggy.android.commonsui.utils.coil;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Base64;
import coil.decode.DataSource;
import coil.decode.o;
import coil.fetch.l;
import coil.util.h;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.b0;
import kotlinx.coroutines.d0;
import okio.f;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonsui.utils.coil.SvgFetcher$fetch$2", f = "SvgFetcher.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcoil/fetch/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcoil/fetch/l;"}, k = 3, mv = {2, 2, 0})
final class SvgFetcher$fetch$2 extends SuspendLambda implements Function2<d0, d<? super l>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f32556a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SvgFetcher$fetch$2(c cVar, d dVar) {
        super(2, dVar);
        this.f32556a = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new SvgFetcher$fetch$2(this.f32556a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SvgFetcher$fetch$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        byte[] bytes;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        c cVar = this.f32556a;
        String str = cVar.f32562a;
        int iQ = StringsKt.Q(str, ',', 0, 6);
        if (iQ == -1) {
            com.google.gson.internal.c.t("Malformed data URI (missing ',' separator): ".concat(b0.I(48, str)));
            return null;
        }
        String strSubstring = str.substring(5, iQ);
        String strSubstring2 = str.substring(iQ + 1);
        if (StringsKt.K(strSubstring, "base64", false)) {
            bytes = Base64.decode(strSubstring2, 0);
            bytes.getClass();
        } else {
            try {
                String strDecode = URLDecoder.decode(strSubstring2, "UTF-8");
                strDecode.getClass();
                byte[] bytes2 = strDecode.getBytes(Charsets.UTF_8);
                bytes2.getClass();
                bytes = bytes2;
            } catch (UnsupportedEncodingException unused) {
                bytes = strSubstring2.getBytes(Charsets.UTF_8);
                bytes.getClass();
            }
        }
        f fVar = new f();
        fVar.write(bytes, 0, bytes.length);
        Context context = cVar.f32563c;
        Bitmap.Config[] configArr = h.f13422a;
        File cacheDir = context.getCacheDir();
        cacheDir.mkdirs();
        return new l(new o(fVar, cacheDir, null), cVar.b, DataSource.MEMORY);
    }
}
