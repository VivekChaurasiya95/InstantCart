package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.model.u;
import com.bumptech.glide.load.model.v;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f15365k = {"_data"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15366a;
    public final v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f15367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uri f15368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f15371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f15372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f15373i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile com.bumptech.glide.load.data.d f15374j;

    public d(Context context, v vVar, v vVar2, Uri uri, int i2, int i3, g gVar, Class cls) {
        this.f15366a = context.getApplicationContext();
        this.b = vVar;
        this.f15367c = vVar2;
        this.f15368d = uri;
        this.f15369e = i2;
        this.f15370f = i3;
        this.f15371g = gVar;
        this.f15372h = cls;
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class a() {
        return this.f15372h;
    }

    public final com.bumptech.glide.load.data.d b() throws Throwable {
        u uVarB;
        Throwable th;
        boolean zIsExternalStorageLegacy = Environment.isExternalStorageLegacy();
        Cursor cursor = null;
        g gVar = this.f15371g;
        int i2 = this.f15370f;
        int i3 = this.f15369e;
        Context context = this.f15366a;
        if (zIsExternalStorageLegacy) {
            Uri uri = this.f15368d;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, f15365k, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            if (TextUtils.isEmpty(string)) {
                                throw new FileNotFoundException("File path was empty in media store for: " + uri);
                            }
                            File file = new File(string);
                            cursorQuery.close();
                            uVarB = this.b.b(file, i3, i2, gVar);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        if (cursor == null) {
                            throw th;
                        }
                        cursor.close();
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            int iCheckSelfPermission = context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION");
            Uri requireOriginal = this.f15368d;
            if (iCheckSelfPermission == 0) {
                requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
            }
            uVarB = this.f15367c.b(requireOriginal, i3, i2, gVar);
        }
        if (uVarB != null) {
            return uVarB.f15380c;
        }
        return null;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c() {
        com.bumptech.glide.load.data.d dVar = this.f15374j;
        if (dVar != null) {
            dVar.c();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
        this.f15373i = true;
        com.bumptech.glide.load.data.d dVar = this.f15374j;
        if (dVar != null) {
            dVar.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final DataSource d() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(Priority priority, com.bumptech.glide.load.data.c cVar) throws Throwable {
        try {
            com.bumptech.glide.load.data.d dVarB = b();
            if (dVarB == null) {
                cVar.b(new IllegalArgumentException("Failed to build fetcher for: " + this.f15368d));
            } else {
                this.f15374j = dVarB;
                if (this.f15373i) {
                    cancel();
                } else {
                    dVarB.e(priority, cVar);
                }
            }
        } catch (FileNotFoundException e2) {
            cVar.b(e2);
        }
    }
}
