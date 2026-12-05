package androidx.loader.content;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Binder;
import android.os.Process;
import android.util.Base64;
import android.view.View;
import androidx.core.os.OperationCanceledException;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Callable, io.reactivex.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10895a;
    public final Object b;

    public b(View view) {
        this.f10895a = 1;
        this.b = new WeakReference(view);
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        return this.b;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f10895a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                a aVar = (a) obj;
                AtomicBoolean atomicBoolean = aVar.f10892c;
                aVar.f10893d.set(true);
                try {
                    Process.setThreadPriority(10);
                    try {
                        aVar.f10894e.d();
                        break;
                    } catch (OperationCanceledException e2) {
                        if (!atomicBoolean.get()) {
                            throw e2;
                        }
                    }
                    Binder.flushPendingCommands();
                    aVar.a(null);
                    return null;
                } catch (Throwable th) {
                    try {
                        atomicBoolean.set(true);
                        throw th;
                    } catch (Throwable th2) {
                        aVar.a(null);
                        throw th2;
                    }
                }
            case 1:
                View view = (View) ((WeakReference) obj).get();
                if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
                    return "";
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                bitmapCreateBitmap.getClass();
                view.draw(new Canvas(bitmapCreateBitmap));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
                String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                strEncodeToString.getClass();
                return strEncodeToString;
            default:
                return obj;
        }
    }

    public /* synthetic */ b(Object obj, int i2) {
        this.f10895a = i2;
        this.b = obj;
    }
}
