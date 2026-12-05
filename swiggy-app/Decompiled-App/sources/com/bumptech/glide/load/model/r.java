package com.bumptech.glide.load.model;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f15359d = {"_data"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15360a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f15361c;

    public /* synthetic */ r(int i2, Object obj, Object obj2) {
        this.f15360a = i2;
        this.b = obj;
        this.f15361c = obj2;
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class a() {
        switch (this.f15360a) {
            case 0:
                return File.class;
            case 1:
                return ((c) this.f15361c).a();
            default:
                return InputStream.class;
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c() {
        switch (this.f15360a) {
            case 0:
            case 1:
                break;
            default:
                try {
                    ((ByteArrayInputStream) this.f15361c).close();
                } catch (IOException unused) {
                    return;
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
        int i2 = this.f15360a;
    }

    @Override // com.bumptech.glide.load.data.d
    public final DataSource d() {
        switch (this.f15360a) {
            case 0:
                break;
            case 1:
                break;
        }
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(Priority priority, com.bumptech.glide.load.data.c cVar) {
        int i2 = this.f15360a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Cursor cursorQuery = ((Context) obj).getContentResolver().query((Uri) this.f15361c, f15359d, null, null, null);
                String string = null;
                if (cursorQuery != null) {
                    try {
                        string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                        cursorQuery.close();
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                    break;
                }
                if (!TextUtils.isEmpty(string)) {
                    cVar.f(new File(string));
                    return;
                }
                cVar.b(new FileNotFoundException("Failed to find file path for: " + ((Uri) this.f15361c)));
                return;
            case 1:
                cVar.f(((c) this.f15361c).p((byte[]) obj));
                return;
            default:
                try {
                    ByteArrayInputStream byteArrayInputStreamA = e.a((String) obj);
                    this.f15361c = byteArrayInputStreamA;
                    cVar.f(byteArrayInputStreamA);
                    return;
                } catch (IllegalArgumentException e2) {
                    cVar.b(e2);
                    return;
                }
        }
    }

    public r(String str, e eVar) {
        this.f15360a = 2;
        this.b = str;
    }

    private final void b() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }
}
