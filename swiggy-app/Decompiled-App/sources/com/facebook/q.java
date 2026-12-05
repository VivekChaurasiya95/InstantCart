package com.facebook;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.widget.ImageView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.wibmo.threeds2.sdk.ui.ChallengeNativeActivity;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends AsyncTask implements TraceFieldInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16387a = 0;
    public Trace b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f16388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f16389d;

    public q(ChallengeNativeActivity challengeNativeActivity, ImageView imageView) {
        this.f16388c = imageView;
    }

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public final void _nr_setTrace(Trace trace) {
        switch (this.f16387a) {
            case 0:
                try {
                    this.b = trace;
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                try {
                    this.b = trace;
                } catch (Exception unused2) {
                    return;
                }
                break;
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        ArrayList arrayListU;
        switch (this.f16387a) {
            case 0:
                try {
                    TraceMachine.enterMethod(this.b, "GraphRequestAsyncTask#doInBackground", null);
                } catch (NoSuchFieldError unused) {
                    TraceMachine.enterMethod(null, "GraphRequestAsyncTask#doInBackground", null);
                }
                Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
                if (set.contains(this)) {
                    TraceMachine.exitMethod();
                    return null;
                }
                try {
                    Void[] voidArr = (Void[]) objArr;
                    if (!set.contains(this)) {
                        try {
                            voidArr.getClass();
                            try {
                                r rVar = (r) this.f16388c;
                                rVar.getClass();
                                String str = p.f16375j;
                                arrayListU = com.moengage.pushbase.a.u(rVar);
                            } catch (Exception e2) {
                                this.f16389d = e2;
                                arrayListU = null;
                            }
                        } catch (Throwable th) {
                            com.facebook.internal.instrument.crashshield.a.a(th, this);
                        }
                        break;
                    } else {
                        arrayListU = null;
                    }
                    TraceMachine.exitMethod();
                    return arrayListU;
                } catch (Throwable th2) {
                    com.facebook.internal.instrument.crashshield.a.a(th2, this);
                    TraceMachine.exitMethod();
                    return null;
                }
                break;
            default:
                try {
                    TraceMachine.enterMethod(this.b, "ChallengeNativeActivity$LoadImages#doInBackground", null);
                    break;
                } catch (NoSuchFieldError unused2) {
                    TraceMachine.enterMethod(null, "ChallengeNativeActivity$LoadImages#doInBackground", null);
                }
                try {
                    this.f16389d = BitmapFactoryInstrumentation.decodeStream(URLConnectionInstrumentation.openConnection(new URL(((String[]) objArr)[0]).openConnection()).getInputStream());
                    break;
                } catch (MalformedURLException e3) {
                    e3.toString();
                } catch (IOException e4) {
                    e4.toString();
                }
                Bitmap bitmap = (Bitmap) this.f16389d;
                TraceMachine.exitMethod();
                return bitmap;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        switch (this.f16387a) {
            case 0:
                try {
                    TraceMachine.enterMethod(this.b, "GraphRequestAsyncTask#onPostExecute", null);
                } catch (NoSuchFieldError unused) {
                    TraceMachine.enterMethod(null, "GraphRequestAsyncTask#onPostExecute", null);
                }
                Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
                if (set.contains(this)) {
                    TraceMachine.exitMethod();
                } else {
                    try {
                        List list = (List) obj;
                        if (!set.contains(this)) {
                            try {
                                list.getClass();
                                super.onPostExecute(list);
                                Exception exc = (Exception) this.f16389d;
                                if (exc != null) {
                                    String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
                                    k kVar = k.f16347a;
                                }
                            } catch (Throwable th) {
                                com.facebook.internal.instrument.crashshield.a.a(th, this);
                            }
                        }
                        TraceMachine.exitMethod();
                    } catch (Throwable th2) {
                        com.facebook.internal.instrument.crashshield.a.a(th2, this);
                        TraceMachine.exitMethod();
                        return;
                    }
                }
                break;
            default:
                try {
                    TraceMachine.enterMethod(this.b, "ChallengeNativeActivity$LoadImages#onPostExecute", null);
                } catch (NoSuchFieldError unused2) {
                    TraceMachine.enterMethod(null, "ChallengeNativeActivity$LoadImages#onPostExecute", null);
                }
                Bitmap bitmapCreateBitmap = (Bitmap) obj;
                ImageView imageView = (ImageView) this.f16388c;
                if (bitmapCreateBitmap != null) {
                    int width = bitmapCreateBitmap.getWidth();
                    int height = bitmapCreateBitmap.getHeight();
                    int iMin = width;
                    int iMin2 = height;
                    int iMax = 0;
                    int iMax2 = 0;
                    for (int i2 = 0; i2 < height; i2++) {
                        for (int i3 = 0; i3 < width; i3++) {
                            if (bitmapCreateBitmap.getPixel(i3, i2) != -1) {
                                iMin2 = Math.min(iMin2, i2);
                                iMax2 = Math.max(iMax2, i2);
                                iMin = Math.min(iMin, i3);
                                iMax = Math.max(iMax, i3);
                            }
                        }
                    }
                    int i4 = iMax - iMin;
                    int i5 = iMax2 - iMin2;
                    if (i4 > 0 && i5 > 0) {
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, iMin, iMin2, i4, i5);
                    }
                }
                imageView.setImageBitmap(bitmapCreateBitmap);
                imageView.requestLayout();
                TraceMachine.exitMethod();
                break;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
        switch (this.f16387a) {
            case 0:
                r rVar = (r) this.f16388c;
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
                    try {
                        super.onPreExecute();
                        k kVar = k.f16347a;
                        if (rVar.f16391a == null) {
                            rVar.f16391a = Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, this);
                        return;
                    }
                    break;
                }
                break;
        }
    }

    public String toString() {
        switch (this.f16387a) {
            case 0:
                return "{RequestAsyncTask:  connection: null, requests: " + ((r) this.f16388c) + "}";
            default:
                return super.toString();
        }
    }

    public q(r rVar) {
        this.f16388c = rVar;
    }

    private final void a() {
    }
}
