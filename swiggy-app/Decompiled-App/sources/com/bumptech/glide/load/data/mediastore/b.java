package com.bumptech.glide.load.data.mediastore;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.j;
import com.bumptech.glide.load.model.e;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15129a;
    public final Comparable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f15130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f15131d;

    public /* synthetic */ b(Comparable comparable, Object obj, int i2) {
        this.f15129a = i2;
        this.b = comparable;
        this.f15130c = obj;
    }

    public static b b(Context context, Uri uri, a aVar) {
        return new b(uri, new c(com.bumptech.glide.c.a(context).f14981c.a().e(), aVar, com.bumptech.glide.c.a(context).f14982d, context.getContentResolver()), 0);
    }

    public static b f(Context context, Uri uri) {
        return b(context, uri, new a(context.getContentResolver(), 0));
    }

    public static b g(Context context, Uri uri) {
        return b(context, uri, new a(context.getContentResolver(), 1));
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class a() {
        switch (this.f15129a) {
            case 0:
                return InputStream.class;
            default:
                switch (((e) this.f15130c).f15334a) {
                    case 2:
                        return ParcelFileDescriptor.class;
                    default:
                        return InputStream.class;
                }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c() {
        switch (this.f15129a) {
            case 0:
                InputStream inputStream = (InputStream) this.f15131d;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                        return;
                    }
                }
                break;
            default:
                Object obj = this.f15131d;
                if (obj != null) {
                    try {
                        switch (((e) this.f15130c).f15334a) {
                            case 2:
                                ((ParcelFileDescriptor) obj).close();
                                break;
                            default:
                                ((InputStream) obj).close();
                                break;
                        }
                    } catch (IOException unused2) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
        int i2 = this.f15129a;
    }

    @Override // com.bumptech.glide.load.data.d
    public final DataSource d() {
        switch (this.f15129a) {
            case 0:
                break;
        }
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(Priority priority, com.bumptech.glide.load.data.c cVar) throws Throwable {
        Object objOpen;
        switch (this.f15129a) {
            case 0:
                try {
                    InputStream inputStreamJ = j();
                    this.f15131d = inputStreamJ;
                    cVar.f(inputStreamJ);
                } catch (FileNotFoundException e2) {
                    if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                        LogInstrumentation.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e2);
                    }
                    cVar.b(e2);
                }
                break;
            default:
                try {
                    e eVar = (e) this.f15130c;
                    File file = (File) this.b;
                    switch (eVar.f15334a) {
                        case 2:
                            objOpen = ParcelFileDescriptor.open(file, 268435456);
                            break;
                        default:
                            objOpen = new FileInputStream(file);
                            break;
                    }
                    this.f15131d = objOpen;
                    cVar.f(objOpen);
                } catch (FileNotFoundException e3) {
                    if (Log.isLoggable("FileLoader", 3)) {
                        LogInstrumentation.d("FileLoader", "Failed to open file", e3);
                    }
                    cVar.b(e3);
                    return;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00da  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0028: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:41), block:B:10:0x0028 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r6v1 */
    public InputStream j() throws Throwable {
        Cursor cursorA;
        ?? r6;
        String string;
        File file;
        InputStream inputStreamOpenInputStream;
        int iA;
        c cVar = (c) this.f15130c;
        ContentResolver contentResolver = cVar.f15133c;
        Uri uri = (Uri) this.b;
        ?? r5 = 0;
        InputStream inputStreamOpenInputStream2 = null;
        try {
            try {
                cursorA = cVar.f15132a.a(uri);
                if (cursorA != null) {
                    try {
                        if (cursorA.moveToFirst()) {
                            string = cursorA.getString(0);
                            cursorA.close();
                        }
                    } catch (SecurityException e2) {
                        e = e2;
                        if (Log.isLoggable("ThumbStreamOpener", 3)) {
                            LogInstrumentation.d("ThumbStreamOpener", "Failed to query for thumbnail for Uri: " + uri, e);
                        }
                        if (cursorA != null) {
                        }
                        string = null;
                        if (TextUtils.isEmpty(string)) {
                            inputStreamOpenInputStream = null;
                        } else {
                            file = new File(string);
                            if (file.exists()) {
                                inputStreamOpenInputStream = null;
                            } else {
                                inputStreamOpenInputStream = null;
                            }
                        }
                        if (inputStreamOpenInputStream != null) {
                            try {
                                try {
                                    inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                                    iA = m.A(cVar.f15134d, inputStreamOpenInputStream2, cVar.b);
                                    if (inputStreamOpenInputStream2 != null) {
                                        try {
                                            inputStreamOpenInputStream2.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                } catch (Throwable th) {
                                    if (0 != 0) {
                                        try {
                                            r5.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (IOException | NullPointerException e3) {
                                if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                    LogInstrumentation.d("ThumbStreamOpener", "Failed to open uri: " + uri, e3);
                                }
                                if (inputStreamOpenInputStream2 != null) {
                                    try {
                                        inputStreamOpenInputStream2.close();
                                    } catch (IOException unused3) {
                                    }
                                }
                                iA = -1;
                            }
                        } else {
                            iA = -1;
                        }
                        if (iA != -1) {
                            return new j(inputStreamOpenInputStream, iA);
                        }
                        return inputStreamOpenInputStream;
                    }
                    if (TextUtils.isEmpty(string)) {
                        inputStreamOpenInputStream = null;
                    } else {
                        file = new File(string);
                        if (file.exists() || 0 >= file.length()) {
                            inputStreamOpenInputStream = null;
                        } else {
                            Uri uriFromFile = Uri.fromFile(file);
                            try {
                                inputStreamOpenInputStream = contentResolver.openInputStream(uriFromFile);
                            } catch (NullPointerException e4) {
                                throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e4));
                            }
                        }
                    }
                    if (inputStreamOpenInputStream != null) {
                        inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                        iA = m.A(cVar.f15134d, inputStreamOpenInputStream2, cVar.b);
                        if (inputStreamOpenInputStream2 != null) {
                            inputStreamOpenInputStream2.close();
                        }
                    } else {
                        iA = -1;
                    }
                    if (iA != -1) {
                        return new j(inputStreamOpenInputStream, iA);
                    }
                    return inputStreamOpenInputStream;
                }
                if (cursorA != null) {
                    cursorA.close();
                }
            } catch (Throwable th2) {
                th = th2;
                r5 = r6;
                if (r5 != 0) {
                    r5.close();
                }
                throw th;
            }
        } catch (SecurityException e5) {
            e = e5;
            cursorA = null;
        } catch (Throwable th3) {
            th = th3;
            if (r5 != 0) {
                r5.close();
            }
            throw th;
        }
        string = null;
        if (TextUtils.isEmpty(string)) {
            inputStreamOpenInputStream = null;
        } else {
            file = new File(string);
            if (file.exists()) {
                inputStreamOpenInputStream = null;
            } else {
                inputStreamOpenInputStream = null;
            }
        }
        if (inputStreamOpenInputStream != null) {
            inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
            iA = m.A(cVar.f15134d, inputStreamOpenInputStream2, cVar.b);
            if (inputStreamOpenInputStream2 != null) {
                inputStreamOpenInputStream2.close();
            }
        } else {
            iA = -1;
        }
        if (iA != -1) {
            return new j(inputStreamOpenInputStream, iA);
        }
        return inputStreamOpenInputStream;
    }

    private final void h() {
    }

    private final void i() {
    }
}
