package com.google.gson.internal;

import android.net.Uri;
import android.view.View;
import androidx.viewpager2.widget.k;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.repositories.cart.services.CartService;
import in.swiggy.swiggylytics.Swiggylytics;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.NoSuchElementException;
import kotlinx.serialization.UnknownFieldException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements ObjectConstructor, k, io.reactivex.functions.b, in.swiggy.android.commons.utils.videoutil.a, in.swiggy.android.commons.utils.urltransformer.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23273a;

    private final void d(Object obj) {
    }

    public static /* synthetic */ void e() {
        throw new OutOfMemoryError();
    }

    public static /* synthetic */ void f(int i2) {
        throw new UnknownFieldException(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void g(int i2, int i3, String str) {
        throw new IllegalArgumentException((str + i2 + ((char) i3)).toString());
    }

    public static /* synthetic */ void h(int i2, String str) {
        throw new IllegalArgumentException(str + i2);
    }

    public static /* synthetic */ void i(int i2, StringBuilder sb) {
        sb.append(i2);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void j(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void k(Object obj, String str, Object obj2) {
        throw new NumberFormatException(str + obj + obj2);
    }

    public static /* synthetic */ void l(String str) throws ProtocolException {
        throw new ProtocolException(str);
    }

    public static /* synthetic */ void m(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException((str + obj + obj2 + obj3).toString());
    }

    public static /* synthetic */ void n(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void o(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void p(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void q(Throwable th) {
        throw new IllegalArgumentException(th);
    }

    public static /* synthetic */ void r(int i2, String str) throws IOException {
        throw new IOException(str + i2);
    }

    public static /* synthetic */ void s(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void t(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void u(String str) {
        throw new NoSuchElementException(str);
    }

    public static /* synthetic */ void v(String str) throws EOFException {
        throw new EOFException(str);
    }

    @Override // in.swiggy.android.commons.utils.videoutil.a
    public Uri a(Uri uri) {
        return uri;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) throws Exception {
        switch (this.f23273a) {
            case 12:
                w.l(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, (Throwable) obj);
                break;
            case 15:
                break;
            case 16:
                CartService.lambda$subscribeListenersToCart$3((Throwable) obj);
                break;
            case 17:
                Swiggylytics swiggylytics = Swiggylytics.f85391g;
                break;
        }
    }

    @Override // in.swiggy.android.commons.utils.urltransformer.a
    public Uri b(Uri uri) {
        return uri;
    }

    @Override // androidx.viewpager2.widget.k
    public void c(View view, float f2) {
        int i2 = HomeActivity.r2;
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        switch (this.f23273a) {
            case 0:
                return ConstructorConstructor.lambda$newCollectionConstructor$11();
            case 1:
                return ConstructorConstructor.lambda$newCollectionConstructor$12();
            default:
                return ConstructorConstructor.lambda$newCollectionConstructor$13();
        }
    }

    public /* synthetic */ c(int i2) {
        this.f23273a = i2;
    }
}
