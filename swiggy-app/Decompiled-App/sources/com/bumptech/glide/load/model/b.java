package com.bumptech.glide.load.model;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15324a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f15325c;

    public b(Context context, j jVar) {
        this.f15324a = 1;
        this.b = context.getApplicationContext();
        this.f15325c = jVar;
    }

    @Override // com.bumptech.glide.load.model.v
    public final boolean a(Object obj) {
        int i2 = this.f15324a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Uri uri = (Uri) obj;
                return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
            case 1:
                return true;
            case 2:
                Iterator it = ((ArrayList) obj2).iterator();
                while (it.hasNext()) {
                    if (((v) it.next()).a(obj)) {
                        return true;
                    }
                }
                return false;
            case 3:
                return true;
            default:
                Uri uri2 = (Uri) obj;
                return "android.resource".equals(uri2.getScheme()) && ((Context) obj2).getPackageName().equals(uri2.getAuthority());
        }
    }

    @Override // com.bumptech.glide.load.model.v
    public final u b(Object obj, int i2, int i3, com.bumptech.glide.load.g gVar) {
        com.bumptech.glide.load.data.k kVar;
        u uVarB;
        Uri uri;
        int i4 = this.f15324a;
        u uVarB2 = null;
        Object obj2 = this.b;
        Object obj3 = this.f15325c;
        switch (i4) {
            case 0:
                Uri uri2 = (Uri) obj;
                String strSubstring = uri2.toString().substring(22);
                com.bumptech.glide.signature.d dVar = new com.bumptech.glide.signature.d(uri2);
                AssetManager assetManager = (AssetManager) obj2;
                switch (((a) obj3).f15321a) {
                    case 0:
                        kVar = new com.bumptech.glide.load.data.k(assetManager, strSubstring, 0);
                        break;
                    default:
                        kVar = new com.bumptech.glide.load.data.k(assetManager, strSubstring, 1);
                        break;
                }
                return new u(dVar, kVar);
            case 1:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) gVar.c(com.bumptech.glide.load.resource.drawable.f.b);
                return new u(new com.bumptech.glide.signature.d(num), new k(theme, theme != null ? theme.getResources() : ((Context) obj2).getResources(), (j) obj3, num.intValue()));
            case 2:
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                ArrayList arrayList3 = new ArrayList();
                com.bumptech.glide.load.d dVar2 = null;
                for (int i5 = 0; i5 < size; i5++) {
                    v vVar = (v) arrayList.get(i5);
                    if (vVar.a(obj) && (uVarB = vVar.b(obj, i2, i3, gVar)) != null) {
                        dVar2 = uVarB.f15379a;
                        arrayList2.add(uVarB.f15380c);
                        arrayList3.addAll(uVarB.b);
                    }
                }
                if (arrayList2.isEmpty() || dVar2 == null) {
                    return null;
                }
                return new u(dVar2, arrayList3, new z(arrayList2, (androidx.core.util.c) obj3));
            case 3:
                Integer num2 = (Integer) obj;
                Resources resources = (Resources) obj3;
                try {
                    uri = Uri.parse("android.resource://" + resources.getResourcePackageName(num2.intValue()) + IOUtils.DIR_SEPARATOR_UNIX + resources.getResourceTypeName(num2.intValue()) + IOUtils.DIR_SEPARATOR_UNIX + resources.getResourceEntryName(num2.intValue()));
                    break;
                } catch (Resources.NotFoundException e2) {
                    if (Log.isLoggable("ResourceLoader", 5)) {
                        LogInstrumentation.w("ResourceLoader", "Received invalid resource id: " + num2, e2);
                    }
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((v) obj2).b(uri, i2, i3, gVar);
            default:
                Uri uri3 = (Uri) obj;
                v vVar2 = (v) obj3;
                List<String> pathSegments = uri3.getPathSegments();
                if (pathSegments.size() == 1) {
                    try {
                        int i6 = Integer.parseInt(uri3.getPathSegments().get(0));
                        if (i6 != 0) {
                            uVarB2 = vVar2.b(Integer.valueOf(i6), i2, i3, gVar);
                        } else if (Log.isLoggable("ResourceUriLoader", 5)) {
                            LogInstrumentation.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri3);
                        }
                        return uVarB2;
                    } catch (NumberFormatException e3) {
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return uVarB2;
                        }
                        LogInstrumentation.w("ResourceUriLoader", "Failed to parse resource id from: " + uri3, e3);
                        return uVarB2;
                    }
                }
                if (pathSegments.size() != 2) {
                    if (!Log.isLoggable("ResourceUriLoader", 5)) {
                        return null;
                    }
                    LogInstrumentation.w("ResourceUriLoader", "Failed to parse resource uri: " + uri3);
                    return null;
                }
                List<String> pathSegments2 = uri3.getPathSegments();
                Context context = (Context) obj2;
                int identifier = context.getResources().getIdentifier(pathSegments2.get(1), pathSegments2.get(0), context.getPackageName());
                if (identifier != 0) {
                    return vVar2.b(Integer.valueOf(identifier), i2, i3, gVar);
                }
                if (!Log.isLoggable("ResourceUriLoader", 5)) {
                    return null;
                }
                LogInstrumentation.w("ResourceUriLoader", "Failed to find resource id for: " + uri3);
                return null;
        }
    }

    public String toString() {
        switch (this.f15324a) {
            case 2:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.b).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    public b(Resources resources, v vVar) {
        this.f15324a = 3;
        this.f15325c = resources;
        this.b = vVar;
    }

    public /* synthetic */ b(int i2, Object obj, Object obj2) {
        this.f15324a = i2;
        this.b = obj;
        this.f15325c = obj2;
    }

    public b(Context context, v vVar) {
        this.f15324a = 4;
        this.b = context.getApplicationContext();
        this.f15325c = vVar;
    }
}
