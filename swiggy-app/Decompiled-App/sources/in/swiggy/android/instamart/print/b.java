package in.swiggy.android.instamart.print;

import android.content.Context;
import android.net.Uri;
import com.facebook.appevents.c;
import com.newrelic.agent.android.payload.AbstractFileStore;
import defpackage.w;
import in.swiggy.android.tejas.commons.error.r;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.print.data.a0;
import in.swiggy.android.tejas.print.usecase.e;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.UUID;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.flow.i;
import okhttp3.MediaType;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.tejas.print.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.print.usecase.a f54049a;
    public final in.swiggy.android.tejas.print.usecase.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f54050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f54051d;

    public b(in.swiggy.android.tejas.print.usecase.a aVar, in.swiggy.android.tejas.print.usecase.b bVar, e eVar, Context context) {
        context.getClass();
        this.f54049a = aVar;
        this.b = bVar;
        this.f54050c = eVar;
        this.f54051d = context;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0155  */
    /* JADX WARN: Code duplicated, block: B:66:0x015f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object a(a0 a0Var, ContinuationImpl continuationImpl) {
        PrintApiManager$uploadMedia$1 printApiManager$uploadMedia$1;
        Ref$ObjectRef ref$ObjectRef;
        File file;
        File file2;
        Context context = this.f54051d;
        if (continuationImpl instanceof PrintApiManager$uploadMedia$1) {
            printApiManager$uploadMedia$1 = (PrintApiManager$uploadMedia$1) continuationImpl;
            int i2 = printApiManager$uploadMedia$1.f54044d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                printApiManager$uploadMedia$1.f54044d = i2 - Integer.MIN_VALUE;
            } else {
                printApiManager$uploadMedia$1 = new PrintApiManager$uploadMedia$1(this, continuationImpl);
            }
        } else {
            printApiManager$uploadMedia$1 = new PrintApiManager$uploadMedia$1(this, continuationImpl);
        }
        Object objK = printApiManager$uploadMedia$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = printApiManager$uploadMedia$1.f54044d;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefZ = w.z(objK);
            try {
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(Uri.parse(a0Var.c()));
                if (inputStreamOpenInputStream == null) {
                    g gVarA = f.a.a(f.Companion, new r(1, "Could not access file", null), null, null, 30);
                    File file3 = (File) ref$ObjectRefZ.f87429a;
                    if (file3 != null) {
                        file3.delete();
                    }
                    return gVarA;
                }
                ref$ObjectRefZ.f87429a = new File(context.getFilesDir(), "upload_" + UUID.randomUUID() + AbstractFileStore.TMP_SUFFIX);
                FileOutputStream fileOutputStream = new FileOutputStream((File) ref$ObjectRefZ.f87429a);
                try {
                    in.swiggy.android.widget.list.unserviceable.restaurant.di.b.k(inputStreamOpenInputStream, fileOutputStream);
                    fileOutputStream.close();
                    if (((File) ref$ObjectRefZ.f87429a).exists() && ((File) ref$ObjectRefZ.f87429a).canRead()) {
                        a aVar = new a(MediaType.INSTANCE.parse(a0Var.b()), ((File) ref$ObjectRefZ.f87429a).length(), ref$ObjectRefZ, new Ref$IntRef(), a0Var);
                        in.swiggy.android.tejas.print.usecase.b bVar = this.b;
                        String absolutePath = ((File) ref$ObjectRefZ.f87429a).getAbsolutePath();
                        absolutePath.getClass();
                        kotlinx.coroutines.flow.g gVarN = i.n(bVar.b(a0.a(a0Var, absolutePath, aVar)), in.swiggy.android.commons.utils.f.b().R0());
                        printApiManager$uploadMedia$1.f54042a = ref$ObjectRefZ;
                        printApiManager$uploadMedia$1.f54044d = 1;
                        objK = i.k(gVarN, printApiManager$uploadMedia$1);
                        if (objK == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        ref$ObjectRef = ref$ObjectRefZ;
                    }
                    g gVarA2 = f.a.a(f.Companion, new r(1, "File does not exist or is not readable", null), null, null, 30);
                    File file4 = (File) ref$ObjectRefZ.f87429a;
                    if (file4 != null) {
                        file4.delete();
                    }
                    return gVarA2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        c.j(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                ref$ObjectRef = ref$ObjectRefZ;
                g gVarA3 = f.a.a(f.Companion, new r(1, "Upload failed: " + e.getMessage(), null), null, null, 30);
                file2 = (File) ref$ObjectRef.f87429a;
                if (file2 != null) {
                    file2.delete();
                }
                return gVarA3;
            } catch (Throwable th3) {
                th = th3;
                ref$ObjectRef = ref$ObjectRefZ;
                file = (File) ref$ObjectRef.f87429a;
                if (file != null) {
                    file.delete();
                }
                throw th;
            }
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ref$ObjectRef = printApiManager$uploadMedia$1.f54042a;
        try {
            try {
                l.b(objK);
            } catch (Exception e3) {
                e = e3;
                g gVarA4 = f.a.a(f.Companion, new r(1, "Upload failed: " + e.getMessage(), null), null, null, 30);
                file2 = (File) ref$ObjectRef.f87429a;
                if (file2 != null) {
                    file2.delete();
                }
                return gVarA4;
            }
        } catch (Throwable th4) {
            th = th4;
            file = (File) ref$ObjectRef.f87429a;
            if (file != null) {
                file.delete();
            }
            throw th;
        }
        f fVar = (f) objK;
        File file5 = (File) ref$ObjectRef.f87429a;
        if (file5 != null) {
            file5.delete();
        }
        return fVar;
    }
}
