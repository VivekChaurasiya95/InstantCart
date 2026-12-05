package com.bumptech.glide;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;
import androidx.core.view.d2;
import com.bumptech.glide.manager.q;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class l extends com.bumptech.glide.request.a {
    public p A;
    public Object B;
    public ArrayList C;
    public l D;
    public l E;
    public boolean F = true;
    public boolean G;
    public boolean H;
    public final Context w;
    public final o x;
    public final Class y;
    public final h z;

    static {
    }

    public l(c cVar, o oVar, Class cls, Context context) {
        com.bumptech.glide.request.g gVar;
        this.x = oVar;
        this.y = cls;
        this.w = context;
        androidx.collection.g gVar2 = oVar.f15523a.f14981c.f15079f;
        p pVar = (p) gVar2.get(cls);
        if (pVar == null) {
            for (Map.Entry entry : (androidx.collection.a) gVar2.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    pVar = (p) entry.getValue();
                }
            }
        }
        this.A = pVar == null ? h.f15074k : pVar;
        this.z = cVar.f14981c;
        Iterator it = oVar.f15530i.iterator();
        while (it.hasNext()) {
            K((com.bumptech.glide.request.f) it.next());
        }
        synchronized (oVar) {
            gVar = oVar.f15531j;
        }
        a(gVar);
    }

    public l K(com.bumptech.glide.request.f fVar) {
        if (this.s) {
            return clone().K(fVar);
        }
        if (fVar != null) {
            if (this.C == null) {
                this.C = new ArrayList();
            }
            this.C.add(fVar);
        }
        A();
        return this;
    }

    @Override // com.bumptech.glide.request.a
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public l a(com.bumptech.glide.request.a aVar) {
        e.g(aVar);
        return (l) super.a(aVar);
    }

    public final l M(l lVar) {
        PackageInfo packageInfo;
        Context context = this.w;
        l lVar2 = (l) lVar.E(context.getTheme());
        ConcurrentHashMap concurrentHashMap = com.bumptech.glide.signature.b.f15601a;
        String packageName = context.getPackageName();
        ConcurrentHashMap concurrentHashMap2 = com.bumptech.glide.signature.b.f15601a;
        com.bumptech.glide.load.d dVar = (com.bumptech.glide.load.d) concurrentHashMap2.get(packageName);
        if (dVar == null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e2) {
                LogInstrumentation.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e2);
                packageInfo = null;
            }
            com.bumptech.glide.signature.d dVar2 = new com.bumptech.glide.signature.d(packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString());
            com.bumptech.glide.load.d dVar3 = (com.bumptech.glide.load.d) concurrentHashMap2.putIfAbsent(packageName, dVar2);
            dVar = dVar3 == null ? dVar2 : dVar3;
        }
        return (l) lVar2.C(new com.bumptech.glide.signature.a(context.getResources().getConfiguration().uiMode & 48, dVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final com.bumptech.glide.request.c N(Object obj, com.bumptech.glide.request.target.i iVar, com.bumptech.glide.request.f fVar, com.bumptech.glide.request.d dVar, p pVar, Priority priority, int i2, int i3, com.bumptech.glide.request.a aVar, Executor executor) {
        com.bumptech.glide.request.d dVar2;
        com.bumptech.glide.request.d bVar;
        com.bumptech.glide.request.a aVar2;
        com.bumptech.glide.request.c hVar;
        Priority priority2;
        if (this.E != null) {
            bVar = new com.bumptech.glide.request.b(obj, dVar);
            dVar2 = bVar;
        } else {
            dVar2 = null;
            bVar = dVar;
        }
        l lVar = this.D;
        h hVar2 = this.z;
        if (lVar == null) {
            aVar2 = aVar;
            hVar = new com.bumptech.glide.request.h(this.w, hVar2, obj, this.B, this.y, aVar2, i2, i3, priority, iVar, fVar, this.C, bVar, hVar2.f15080g, pVar.f15532a, executor);
        } else {
            if (this.H) {
                defpackage.e.f("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
                return null;
            }
            p pVar2 = lVar.F ? pVar : lVar.A;
            if (com.bumptech.glide.request.a.m(lVar.f15539a, 8)) {
                priority2 = this.D.f15540c;
            } else {
                int i4 = k.b[priority.ordinal()];
                if (i4 == 1) {
                    priority2 = Priority.NORMAL;
                } else if (i4 == 2) {
                    priority2 = Priority.HIGH;
                } else {
                    if (i4 != 3 && i4 != 4) {
                        d2.q(this.f15540c, "unknown priority: ");
                        return null;
                    }
                    priority2 = Priority.IMMEDIATE;
                }
            }
            Priority priority3 = priority2;
            l lVar2 = this.D;
            int i5 = lVar2.f15547j;
            int i6 = lVar2.f15546i;
            if (com.bumptech.glide.util.n.j(i2, i3)) {
                l lVar3 = this.D;
                if (!com.bumptech.glide.util.n.j(lVar3.f15547j, lVar3.f15546i)) {
                    i5 = aVar.f15547j;
                    i6 = aVar.f15546i;
                }
            }
            com.bumptech.glide.request.i iVar2 = new com.bumptech.glide.request.i(obj, bVar);
            com.bumptech.glide.request.h hVar3 = new com.bumptech.glide.request.h(this.w, hVar2, obj, this.B, this.y, aVar, i2, i3, priority, iVar, fVar, this.C, iVar2, hVar2.f15080g, pVar.f15532a, executor);
            this.H = true;
            l lVar4 = this.D;
            com.bumptech.glide.request.c cVarN = lVar4.N(obj, iVar, fVar, iVar2, pVar2, priority3, i5, i6, lVar4, executor);
            this.H = false;
            iVar2.k(hVar3, cVarN);
            aVar2 = aVar;
            hVar = iVar2;
        }
        if (dVar2 == null) {
            return hVar;
        }
        l lVar5 = this.E;
        int i7 = lVar5.f15547j;
        int i8 = lVar5.f15546i;
        if (com.bumptech.glide.util.n.j(i2, i3)) {
            l lVar6 = this.E;
            if (!com.bumptech.glide.util.n.j(lVar6.f15547j, lVar6.f15546i)) {
                i7 = aVar2.f15547j;
                i8 = aVar2.f15546i;
            }
        }
        l lVar7 = this.E;
        com.bumptech.glide.request.b bVar2 = dVar2;
        bVar2.k(hVar, lVar7.N(obj, iVar, fVar, bVar2, lVar7.A, lVar7.f15540c, i7, i8, lVar7, executor));
        return bVar2;
    }

    @Override // com.bumptech.glide.request.a
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public l clone() {
        l lVar = (l) super.clone();
        lVar.A = lVar.A.clone();
        if (lVar.C != null) {
            lVar.C = new ArrayList(lVar.C);
        }
        l lVar2 = lVar.D;
        if (lVar2 != null) {
            lVar.D = lVar2.clone();
        }
        l lVar3 = lVar.E;
        if (lVar3 != null) {
            lVar.E = lVar3.clone();
        }
        return lVar;
    }

    public final com.bumptech.glide.request.target.f P(ImageView imageView) {
        com.bumptech.glide.request.a aVarP;
        com.bumptech.glide.request.target.f eVar;
        com.bumptech.glide.util.n.a();
        e.g(imageView);
        if (!com.bumptech.glide.request.a.m(this.f15539a, Barcode.FORMAT_PDF417) && this.f15550m && imageView.getScaleType() != null) {
            switch (k.f15104a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarP = clone().p();
                    break;
                case 2:
                    aVarP = clone().q();
                    break;
                case 3:
                case 4:
                case 5:
                    aVarP = clone().r();
                    break;
                case 6:
                    aVarP = clone().q();
                    break;
                default:
                    aVarP = this;
                    break;
            }
        } else {
            aVarP = this;
        }
        this.z.f15076c.getClass();
        Class cls = this.y;
        if (Bitmap.class.equals(cls)) {
            eVar = new com.bumptech.glide.request.target.a(imageView);
        } else {
            if (!Drawable.class.isAssignableFrom(cls)) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.l(cls, "Unhandled class: ", ", try .as*(Class).transcode(ResourceTranscoder)"));
                return null;
            }
            eVar = new com.bumptech.glide.request.target.e(imageView);
        }
        Q(eVar, null, aVarP, com.bumptech.glide.util.f.f15609a);
        return eVar;
    }

    public final com.bumptech.glide.request.target.i Q(com.bumptech.glide.request.target.i iVar, com.bumptech.glide.request.e eVar, com.bumptech.glide.request.a aVar, Executor executor) {
        e.g(iVar);
        if (!this.G) {
            com.google.gson.internal.c.t("You must call #load() before calling #into()");
            return null;
        }
        com.bumptech.glide.request.c cVarN = N(new Object(), iVar, eVar, null, this.A, aVar.f15540c, aVar.f15547j, aVar.f15546i, aVar, executor);
        com.bumptech.glide.request.c cVarA = iVar.a();
        if (cVarN.g(cVarA) && (aVar.f15545h || !cVarA.b())) {
            e.h(cVarA, "Argument must not be null");
            if (!cVarA.isRunning()) {
                cVarA.h();
            }
            return iVar;
        }
        this.x.n(iVar);
        iVar.h(cVarN);
        o oVar = this.x;
        synchronized (oVar) {
            oVar.f15527f.f15519a.add(iVar);
            q qVar = oVar.f15525d;
            ((Set) qVar.f15517c).add(cVarN);
            if (qVar.b) {
                cVarN.clear();
                if (Log.isLoggable("RequestTracker", 2)) {
                    LogInstrumentation.v("RequestTracker", "Paused, delaying request");
                }
                ((HashSet) qVar.f15518d).add(cVarN);
            } else {
                cVarN.h();
            }
        }
        return iVar;
    }

    public l R(com.bumptech.glide.request.f fVar) {
        if (this.s) {
            return clone().R(fVar);
        }
        this.C = null;
        return K(fVar);
    }

    public l S(Bitmap bitmap) {
        return Y(bitmap).a((com.bumptech.glide.request.g) new com.bumptech.glide.request.g().g(com.bumptech.glide.load.engine.o.f15274c));
    }

    public l T(Drawable drawable) {
        return Y(drawable).a((com.bumptech.glide.request.g) new com.bumptech.glide.request.g().g(com.bumptech.glide.load.engine.o.f15274c));
    }

    public l U(Uri uri) {
        l lVarY = Y(uri);
        return (uri == null || !"android.resource".equals(uri.getScheme())) ? lVarY : M(lVarY);
    }

    public l V(Integer num) {
        return M(Y(num));
    }

    public l W(Object obj) {
        return Y(obj);
    }

    public l X(String str) {
        return Y(str);
    }

    public final l Y(Object obj) {
        if (this.s) {
            return clone().Y(obj);
        }
        this.B = obj;
        this.G = true;
        A();
        return this;
    }

    public final void Z() {
        Q(com.bumptech.glide.request.target.h.i(this.x, Integer.MIN_VALUE, Integer.MIN_VALUE), null, this, com.bumptech.glide.util.f.f15609a);
    }

    public final com.bumptech.glide.request.e a0(int i2, int i3) {
        com.bumptech.glide.request.e eVar = new com.bumptech.glide.request.e(i2, i3);
        Q(eVar, eVar, this, com.bumptech.glide.util.f.b);
        return eVar;
    }

    public final void b0() {
        a0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public l c0(l lVar) {
        if (this.s) {
            return clone().c0(lVar);
        }
        this.D = lVar;
        A();
        return this;
    }

    public l d0(com.bumptech.glide.load.resource.drawable.d dVar) {
        if (this.s) {
            return clone().d0(dVar);
        }
        this.A = dVar;
        this.F = false;
        A();
        return this;
    }

    @Override // com.bumptech.glide.request.a
    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return super.equals(lVar) && Objects.equals(this.y, lVar.y) && this.A.equals(lVar.A) && Objects.equals(this.B, lVar.B) && Objects.equals(this.C, lVar.C) && Objects.equals(this.D, lVar.D) && Objects.equals(this.E, lVar.E) && this.F == lVar.F && this.G == lVar.G;
    }

    @Override // com.bumptech.glide.request.a
    public final int hashCode() {
        return com.bumptech.glide.util.n.g(this.G ? 1 : 0, com.bumptech.glide.util.n.g(this.F ? 1 : 0, com.bumptech.glide.util.n.h(com.bumptech.glide.util.n.h(com.bumptech.glide.util.n.h(com.bumptech.glide.util.n.h(com.bumptech.glide.util.n.h(com.bumptech.glide.util.n.h(com.bumptech.glide.util.n.h(super.hashCode(), this.y), this.A), this.B), this.C), this.D), this.E), null)));
    }
}
