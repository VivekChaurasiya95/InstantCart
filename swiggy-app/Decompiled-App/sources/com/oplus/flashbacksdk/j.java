package com.oplus.flashbacksdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f25080a;

    public j(m mVar) {
        this.f25080a = mVar;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        super.onBindingDied(componentName);
        this.f25080a.f25086e = false;
        this.f25080a.f25088g = null;
        LogInstrumentation.d("FlashViews", "onBindingDied");
        m mVar = this.f25080a;
        mVar.f25091j.unlinkToDeath(mVar.f25090i, 0);
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        super.onNullBinding(componentName);
        LogInstrumentation.d("FlashViews", "onNullBinding");
        m mVar = this.f25080a;
        mVar.g(mVar.f25093l, true);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        p pVar;
        if (iBinder == null) {
            LogInstrumentation.e("FlashViews", "FlashViewsService connect failed for null binder. Contact the FlashBack SDK developer for more detail.");
            return;
        }
        LogInstrumentation.d("FlashViews", "onServiceConnected");
        m mVar = this.f25080a;
        int i2 = o.f25096a;
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.oplus.flashbacksdk.IViewsService");
        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof p)) {
            n nVar = new n();
            nVar.f25095a = iBinder;
            pVar = nVar;
        } else {
            pVar = (p) iInterfaceQueryLocalInterface;
        }
        mVar.f25088g = pVar;
        Bundle bundle = new Bundle();
        bundle.setClassLoader(FlashViews.class.getClassLoader());
        bundle.putParcelable("FlashViews", this.f25080a.f25094m);
        p pVar2 = this.f25080a.f25088g;
        pVar2.getClass();
        l lVar = this.f25080a.f25091j;
        n nVar2 = (n) pVar2;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.oplus.flashbacksdk.IViewsService");
            if (lVar == null) {
                lVar = null;
            }
            parcelObtain.writeStrongBinder(lVar);
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            nVar2.f25095a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain2.readInt();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            this.f25080a.f25086e = true;
            m mVar2 = this.f25080a;
            mVar2.f25091j.linkToDeath(mVar2.f25090i, 0);
            m mVar3 = this.f25080a;
            if (!mVar3.n) {
                synchronized (mVar3.b) {
                    this.f25080a.b.notify();
                }
                return;
            }
            Drawable drawableLoadIcon = mVar3.f25093l.getApplicationInfo().loadIcon(mVar3.f25093l.getPackageManager());
            drawableLoadIcon.getClass();
            int intrinsicWidth = drawableLoadIcon.getIntrinsicWidth();
            int intrinsicHeight = drawableLoadIcon.getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawableLoadIcon.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
            drawableLoadIcon.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawableLoadIcon.draw(new Canvas(bitmapCreateBitmap));
            bitmapCreateBitmap.getClass();
            if (!mVar3.f25085d) {
                LogInstrumentation.w("FlashViews", "service is not init, setSmallImage failed!");
                return;
            }
            if (bitmapCreateBitmap.getByteCount() > 3145728 || bitmapCreateBitmap.getWidth() > 650 || bitmapCreateBitmap.getHeight() > 500) {
                LogInstrumentation.w("FlashViews", "Bitmap is invalid for oversize, setSmallImage(ImageViewSmall) failed!");
                return;
            }
            FlashViewsManager$BitmapResAction flashViewsManager$BitmapResAction = new FlashViewsManager$BitmapResAction();
            flashViewsManager$BitmapResAction.f25076a = 3;
            flashViewsManager$BitmapResAction.b = new WeakReference(bitmapCreateBitmap);
            if (mVar3.f25085d) {
                mVar3.c(new FlashViewsManager$addViewAction$1(mVar3, flashViewsManager$BitmapResAction));
            }
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        LogInstrumentation.d("FlashViews", "onServiceDisconnected");
        this.f25080a.f25086e = false;
        m mVar = this.f25080a;
        mVar.f25088g = null;
        mVar.f25091j.unlinkToDeath(mVar.f25090i, 0);
        synchronized (this.f25080a.b) {
            this.f25080a.b.notify();
        }
    }
}
