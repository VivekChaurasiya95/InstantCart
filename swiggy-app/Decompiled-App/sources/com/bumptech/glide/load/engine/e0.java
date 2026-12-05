package com.bumptech.glide.load.engine;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements com.bumptech.glide.load.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.bumptech.glide.util.j f15214j = new com.bumptech.glide.util.j(50);
    public final com.bumptech.glide.load.engine.bitmap_recycle.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.load.d f15215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.bumptech.glide.load.d f15216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class f15219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.bumptech.glide.load.g f15220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.bumptech.glide.load.j f15221i;

    public e0(com.bumptech.glide.load.engine.bitmap_recycle.h hVar, com.bumptech.glide.load.d dVar, com.bumptech.glide.load.d dVar2, int i2, int i3, com.bumptech.glide.load.j jVar, Class cls, com.bumptech.glide.load.g gVar) {
        this.b = hVar;
        this.f15215c = dVar;
        this.f15216d = dVar2;
        this.f15217e = i2;
        this.f15218f = i3;
        this.f15221i = jVar;
        this.f15219g = cls;
        this.f15220h = gVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.bumptech.glide.load.d
    public final void b(MessageDigest messageDigest) {
        Object objE;
        com.bumptech.glide.load.engine.bitmap_recycle.h hVar = this.b;
        synchronized (hVar) {
            com.bumptech.glide.load.engine.bitmap_recycle.g gVar = hVar.b;
            com.bumptech.glide.load.engine.bitmap_recycle.j jVarA0 = (com.bumptech.glide.load.engine.bitmap_recycle.j) ((ArrayDeque) gVar.f7738a).poll();
            if (jVarA0 == null) {
                jVarA0 = gVar.a0();
            }
            com.bumptech.glide.load.engine.bitmap_recycle.f fVar = (com.bumptech.glide.load.engine.bitmap_recycle.f) jVarA0;
            fVar.b = 8;
            fVar.f15156c = byte[].class;
            objE = hVar.e(fVar, byte[].class);
        }
        byte[] bArr = (byte[]) objE;
        ByteBuffer.wrap(bArr).putInt(this.f15217e).putInt(this.f15218f).array();
        this.f15216d.b(messageDigest);
        this.f15215c.b(messageDigest);
        messageDigest.update(bArr);
        com.bumptech.glide.load.j jVar = this.f15221i;
        if (jVar != null) {
            jVar.b(messageDigest);
        }
        this.f15220h.b(messageDigest);
        com.bumptech.glide.util.j jVar2 = f15214j;
        Class cls = this.f15219g;
        byte[] bytes = (byte[]) jVar2.a(cls);
        if (bytes == null) {
            bytes = cls.getName().getBytes(com.bumptech.glide.load.d.f15107a);
            jVar2.d(cls, bytes);
        }
        messageDigest.update(bytes);
        this.b.g(bArr);
    }

    @Override // com.bumptech.glide.load.d
    public final boolean equals(Object obj) {
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            if (this.f15218f == e0Var.f15218f && this.f15217e == e0Var.f15217e && com.bumptech.glide.util.n.b(this.f15221i, e0Var.f15221i) && this.f15219g.equals(e0Var.f15219g) && this.f15215c.equals(e0Var.f15215c) && this.f15216d.equals(e0Var.f15216d) && this.f15220h.equals(e0Var.f15220h)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.d
    public final int hashCode() {
        int iHashCode = ((((this.f15216d.hashCode() + (this.f15215c.hashCode() * 31)) * 31) + this.f15217e) * 31) + this.f15218f;
        com.bumptech.glide.load.j jVar = this.f15221i;
        if (jVar != null) {
            iHashCode = (iHashCode * 31) + jVar.hashCode();
        }
        int iHashCode2 = this.f15219g.hashCode();
        return this.f15220h.b.hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f15215c + ", signature=" + this.f15216d + ", width=" + this.f15217e + ", height=" + this.f15218f + ", decodedResourceClass=" + this.f15219g + ", transformation='" + this.f15221i + "', options=" + this.f15220h + '}';
    }
}
