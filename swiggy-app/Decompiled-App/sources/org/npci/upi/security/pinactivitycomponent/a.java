package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.widget.ImageView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public class a extends AsyncTask implements TraceFieldInterface {
    public Trace _nr_trace;
    private String b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f90649d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f90647a = "(https)?:\\/\\/.*\\.(?:png|jpg)";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f90648c = null;

    public a(Context context, String str) {
        this.f90649d = context;
        this.b = str;
    }

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0042 A[EXC_TOP_SPLITTER, PHI: r0
  0x0042: PHI (r0v2 java.io.InputStream) = (r0v0 java.io.InputStream), (r0v0 java.io.InputStream), (r0v4 java.io.InputStream) binds: [B:24:0x0058, B:26:0x005c, B:15:0x0040] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public Bitmap a(String... strArr) {
        InputStream inputStream = null;
        try {
            try {
                try {
                    if (!Pattern.compile(this.f90647a).matcher(this.b).matches()) {
                        throw new IOException("Pattern didn't match");
                    }
                    inputStream = URLConnectionInstrumentation.openConnection(new URL(this.b).openConnection()).getInputStream();
                    Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStream);
                    this.f90648c = bitmapDecodeStream;
                    if (bitmapDecodeStream != null) {
                        this.f90648c = Bitmap.createScaledBitmap(bitmapDecodeStream, 50, 50, false);
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e2) {
                            q.a("NPCIFragment", e2);
                        }
                    }
                    return this.f90648c;
                } catch (MalformedURLException e3) {
                    q.a("NPCIFragment", e3);
                    if (0 != 0) {
                        inputStream.close();
                    }
                }
            } catch (IOException e4) {
                q.a("NPCIFragment", e4);
                if (0 != 0) {
                    inputStream.close();
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException e5) {
                    q.a("NPCIFragment", e5);
                }
            }
            throw th;
        }
    }

    @Override // android.os.AsyncTask
    public /* synthetic */ Object doInBackground(Object[] objArr) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "a#doInBackground", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "a#doInBackground", null);
        }
        Bitmap bitmapA = a((String[]) objArr);
        TraceMachine.exitMethod();
        return bitmapA;
    }

    @Override // android.os.AsyncTask
    public /* synthetic */ void onPostExecute(Object obj) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "a#onPostExecute", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "a#onPostExecute", null);
        }
        a((Bitmap) obj);
        TraceMachine.exitMethod();
    }

    public void a(Bitmap bitmap) {
        Context context = this.f90649d;
        try {
            if (bitmap != null) {
                ((ImageView) ((GetCredential) context).findViewById(R.id.bank_image)).setImageBitmap(bitmap);
            } else {
                Resources resources = ((GetCredential) context).getResources();
                ((ImageView) ((GetCredential) this.f90649d).findViewById(R.id.bank_image)).setImageDrawable(resources.getDrawable(resources.getIdentifier(this.b, "drawable", ((GetCredential) this.f90649d).getPackageName())));
            }
            ((ImageView) ((GetCredential) this.f90649d).findViewById(R.id.bank_image)).setVisibility(0);
        } catch (Exception e2) {
            q.a("NPCIFragment", e2);
        }
    }
}
