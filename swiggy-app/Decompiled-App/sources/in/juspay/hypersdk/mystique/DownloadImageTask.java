package in.juspay.hypersdk.mystique;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.juspay.hypersdk.core.DuiCallback;
import java.lang.ref.WeakReference;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class DownloadImageTask extends AsyncTask implements TraceFieldInterface {
    private static int downloadCount;
    public Trace _nr_trace;
    private final BaseAdapter adapter;
    private final BitmapCache bitmapCache;
    private final WeakReference<Context> contextWeakReference;
    private final DuiCallback duiCallback;
    private String imageUrl;
    boolean isTriggerNotify;
    private final Integer palceHolder;

    public DownloadImageTask(BaseAdapter baseAdapter, Integer num, Context context, BitmapCache bitmapCache, DuiCallback duiCallback, ImageView imageView) {
        this.adapter = baseAdapter;
        this.palceHolder = num;
        this.contextWeakReference = new WeakReference<>(context);
        this.bitmapCache = bitmapCache;
        this.duiCallback = duiCallback;
        int i2 = downloadCount;
        if (i2 == 0) {
            this.isTriggerNotify = true;
        } else {
            this.isTriggerNotify = false;
        }
        downloadCount = (i2 + 1) % 5;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.net.HttpURLConnection, java.net.URLConnection, javax.net.ssl.HttpsURLConnection] */
    private Bitmap getImage(String str) throws Throwable {
        ?? r1 = 0;
        try {
            if (this.bitmapCache.get(str) == null) {
                try {
                    str = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(new URL(str).openConnection());
                    try {
                        str.setDoInput(true);
                        str.connect();
                        Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(str.getInputStream());
                        str.disconnect();
                        return bitmapDecodeStream;
                    } catch (Exception unused) {
                        try {
                            Context context = this.contextWeakReference.get();
                            if (context != null) {
                                Bitmap bitmapDecodeResource = BitmapFactoryInstrumentation.decodeResource(context.getResources(), this.palceHolder.intValue());
                                if (str != 0) {
                                    str.disconnect();
                                }
                                return bitmapDecodeResource;
                            }
                        } catch (Exception unused2) {
                            this.duiCallback.getLogger().e("IMG_ERR", "Not able to apply placeholder");
                        }
                        if (str != 0) {
                            str.disconnect();
                        }
                        return null;
                    }
                } catch (Exception unused3) {
                    str = 0;
                } catch (Throwable th) {
                    th = th;
                    if (r1 != 0) {
                        r1.disconnect();
                    }
                    throw th;
                }
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            r1 = str;
            if (r1 != 0) {
                r1.disconnect();
            }
            throw th;
        }
    }

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "DownloadImageTask#doInBackground", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "DownloadImageTask#doInBackground", null);
        }
        Bitmap bitmapDoInBackground = doInBackground((String[]) objArr);
        TraceMachine.exitMethod();
        return bitmapDoInBackground;
    }

    public void onPostExecute(Bitmap bitmap) {
        super.onPostExecute(bitmap);
        if (bitmap != null) {
            this.bitmapCache.put(this.imageUrl, bitmap);
            BaseAdapter baseAdapter = this.adapter;
            if (baseAdapter == null) {
                this.duiCallback.getLogger().e("IMG_ERR", "Fetching image from url failed. Null adapter passed");
            } else if (this.isTriggerNotify) {
                baseAdapter.notifyDataSetChanged();
            }
        }
    }

    public Bitmap doInBackground(String... strArr) {
        String str = strArr[0];
        this.imageUrl = str;
        return getImage(str);
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "DownloadImageTask#onPostExecute", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "DownloadImageTask#onPostExecute", null);
        }
        onPostExecute((Bitmap) obj);
        TraceMachine.exitMethod();
    }
}
