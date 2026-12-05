package androidx.appcompat.widget;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.facebook.GraphRequest$ParcelableResourceWithMimeType;
import com.newrelic.agent.android.util.Constants;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes.dex */
public final class u2 implements com.facebook.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f831a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f833d;

    @Override // com.facebook.o
    public void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        c(str, null, null);
        f("%s", str2);
        h();
        ((com.facebook.internal.r) this.f833d).a();
    }

    public void b(String str, Object... objArr) throws IOException {
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f832c;
        if (this.b) {
            Locale locale = Locale.US;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            String strEncode = URLEncoder.encode(String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)), "UTF-8");
            strEncode.getClass();
            byte[] bytes = strEncode.getBytes(Charsets.UTF_8);
            bytes.getClass();
            filterOutputStream.write(bytes);
            return;
        }
        if (this.f831a) {
            Charset charset = Charsets.UTF_8;
            byte[] bytes2 = "--".getBytes(charset);
            bytes2.getClass();
            filterOutputStream.write(bytes2);
            byte[] bytes3 = com.facebook.p.f16375j.getBytes(charset);
            bytes3.getClass();
            filterOutputStream.write(bytes3);
            byte[] bytes4 = "\r\n".getBytes(charset);
            bytes4.getClass();
            filterOutputStream.write(bytes4);
            this.f831a = false;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, objArr.length);
        byte[] bytes5 = String.format(str, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length)).getBytes(Charsets.UTF_8);
        bytes5.getClass();
        filterOutputStream.write(bytes5);
    }

    public void c(String str, String str2, String str3) throws IOException {
        if (this.b) {
            FilterOutputStream filterOutputStream = (FilterOutputStream) this.f832c;
            byte[] bytes = String.format("%s=", Arrays.copyOf(new Object[]{str}, 1)).getBytes(Charsets.UTF_8);
            bytes.getClass();
            filterOutputStream.write(bytes);
            return;
        }
        b("Content-Disposition: form-data; name=\"%s\"", str);
        if (str2 != null) {
            b("; filename=\"%s\"", str2);
        }
        f("", new Object[0]);
        if (str3 != null) {
            f("%s: %s", Constants.Network.CONTENT_TYPE_HEADER, str3);
        }
        f("", new Object[0]);
    }

    public void d(Uri uri, String str, String str2) throws Throwable {
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f832c;
        str.getClass();
        uri.getClass();
        if (str2 == null) {
            str2 = "content/unknown";
        }
        c(str, str, str2);
        int iK = com.facebook.internal.x.K(com.facebook.k.a().getContentResolver().openInputStream(uri), filterOutputStream);
        f("", new Object[0]);
        h();
        com.facebook.internal.r rVar = (com.facebook.internal.r) this.f833d;
        String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iK)}, 1));
        rVar.a();
    }

    public void e(String str, ParcelFileDescriptor parcelFileDescriptor, String str2) throws Throwable {
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f832c;
        str.getClass();
        parcelFileDescriptor.getClass();
        if (str2 == null) {
            str2 = "content/unknown";
        }
        c(str, str, str2);
        int iK = com.facebook.internal.x.K(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), filterOutputStream);
        f("", new Object[0]);
        h();
        com.facebook.internal.r rVar = (com.facebook.internal.r) this.f833d;
        String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iK)}, 1));
        rVar.a();
    }

    public void f(String str, Object... objArr) throws IOException {
        b(str, Arrays.copyOf(objArr, objArr.length));
        if (this.b) {
            return;
        }
        b("\r\n", new Object[0]);
    }

    public void g(String str, Object obj, com.facebook.p pVar) {
        com.facebook.internal.r rVar = (com.facebook.internal.r) this.f833d;
        str.getClass();
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f832c;
        String str2 = com.facebook.p.f16375j;
        if (com.moengage.pushbase.a.E(obj)) {
            a(str, com.moengage.pushbase.a.r(obj));
            return;
        }
        if (obj instanceof Bitmap) {
            c(str, str, "image/png");
            ((Bitmap) obj).compress(Bitmap.CompressFormat.PNG, 100, filterOutputStream);
            f("", new Object[0]);
            h();
            rVar.a();
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            c(str, str, "content/unknown");
            filterOutputStream.write(bArr);
            f("", new Object[0]);
            h();
            String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bArr.length)}, 1));
            rVar.a();
            return;
        }
        if (obj instanceof Uri) {
            d((Uri) obj, str, null);
            return;
        }
        if (obj instanceof ParcelFileDescriptor) {
            e(str, (ParcelFileDescriptor) obj, null);
            return;
        }
        if (!(obj instanceof GraphRequest$ParcelableResourceWithMimeType)) {
            com.google.gson.internal.c.t("value is not a supported type.");
            return;
        }
        GraphRequest$ParcelableResourceWithMimeType graphRequest$ParcelableResourceWithMimeType = (GraphRequest$ParcelableResourceWithMimeType) obj;
        Parcelable parcelable = graphRequest$ParcelableResourceWithMimeType.b;
        String str3 = graphRequest$ParcelableResourceWithMimeType.f15919a;
        if (parcelable instanceof ParcelFileDescriptor) {
            e(str, (ParcelFileDescriptor) parcelable, str3);
        } else if (parcelable instanceof Uri) {
            d((Uri) parcelable, str, str3);
        } else {
            com.google.gson.internal.c.t("value is not a supported type.");
        }
    }

    public void h() throws IOException {
        if (!this.b) {
            f("--%s", com.facebook.p.f16375j);
            return;
        }
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f832c;
        byte[] bytes = "&".getBytes(Charsets.UTF_8);
        bytes.getClass();
        filterOutputStream.write(bytes);
    }
}
