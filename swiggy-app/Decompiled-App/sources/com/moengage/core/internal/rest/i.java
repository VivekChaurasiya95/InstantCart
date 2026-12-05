package com.moengage.core.internal.rest;

import android.net.Uri;
import com.bumptech.glide.manager.q;
import com.moengage.core.internal.rest.exceptions.InvalidRequestException;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f24538a;
    public final RequestType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f24539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z f24540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f24542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f24543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f24544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public q f24545i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f24546j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f24547k;

    public i(Uri uri, RequestType requestType) {
        uri.getClass();
        requestType.getClass();
        this.f24538a = uri;
        this.b = requestType;
        this.f24539c = new LinkedHashMap();
        this.f24541e = "application/json";
        this.f24542f = 10;
        this.f24543g = true;
        this.f24544h = new ArrayList();
        this.f24545i = new q(false, "", "");
        this.f24547k = com.google.android.play.core.appupdate.b.b;
    }

    public final h a() throws InvalidKeyException {
        if (this.b == RequestType.GET && this.f24540d != null) {
            throw new InvalidRequestException();
        }
        q qVar = this.f24545i;
        if (qVar.b && (((String) qVar.f15517c).length() == 0 || ((String) this.f24545i.f15518d).length() == 0)) {
            throw new InvalidKeyException("Encryption key & version cannot be null.");
        }
        return new h(this.b, this.f24539c, this.f24540d, this.f24541e, this.f24538a, this.f24542f, this.f24543g, this.f24544h, this.f24545i, this.f24546j, this.f24547k);
    }
}
