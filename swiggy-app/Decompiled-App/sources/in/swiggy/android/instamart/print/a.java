package in.swiggy.android.instamart.print;

import com.facebook.appevents.c;
import in.swiggy.android.tejas.print.data.a0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.g;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends RequestBody {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaType f54045a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f54046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$IntRef f54047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f54048e;

    public a(MediaType mediaType, long j2, Ref$ObjectRef ref$ObjectRef, Ref$IntRef ref$IntRef, a0 a0Var) {
        this.f54045a = mediaType;
        this.b = j2;
        this.f54046c = ref$ObjectRef;
        this.f54047d = ref$IntRef;
        this.f54048e = a0Var;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        return this.b;
    }

    @Override // okhttp3.RequestBody
    /* JADX INFO: renamed from: contentType */
    public final MediaType getContentType() {
        return this.f54045a;
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(g gVar) throws IOException {
        gVar.getClass();
        FileInputStream fileInputStream = new FileInputStream((File) this.f54046c.f87429a);
        long j2 = this.b;
        Ref$IntRef ref$IntRef = this.f54047d;
        a0 a0Var = this.f54048e;
        try {
            byte[] bArr = new byte[8192];
            long j3 = 0;
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 == -1) {
                    fileInputStream.close();
                    return;
                }
                gVar.a0(0, bArr, i2);
                j3 += (long) i2;
                int i3 = (int) ((100 * j3) / j2);
                if (ref$IntRef.f87427a < i3) {
                    Function1 function1E = a0Var.e();
                    if (function1E != null) {
                        function1E.invoke(Integer.valueOf(i3));
                    }
                    ref$IntRef.f87427a = i3;
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                c.j(fileInputStream, th);
                throw th2;
            }
        }
    }
}
