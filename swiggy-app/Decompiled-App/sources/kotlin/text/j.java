package kotlin.text;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final g f87554d = new g(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f87555e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f87556a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f87557c;

    static {
        e eVar = f.f87551a;
        eVar.getClass();
        f fVar = f.b;
        h hVar = i.b;
        hVar.getClass();
        i iVar = i.f87552c;
        f87555e = new j(false, fVar, iVar);
        eVar.getClass();
        hVar.getClass();
        new j(true, fVar, iVar);
    }

    public j(boolean z, f fVar, i iVar) {
        fVar.getClass();
        iVar.getClass();
        this.f87556a = z;
        this.b = fVar;
        this.f87557c = iVar;
    }

    public final String toString() {
        StringBuilder sbY = androidx.camera.camera2.internal.l.y("HexFormat(\n    upperCase = ");
        sbY.append(this.f87556a);
        sbY.append(",\n    bytes = BytesHexFormat(\n");
        this.b.a(sbY, "        ");
        sbY.append('\n');
        sbY.append("    ),");
        sbY.append('\n');
        sbY.append("    number = NumberHexFormat(");
        sbY.append('\n');
        this.f87557c.a(sbY, "        ");
        sbY.append('\n');
        sbY.append("    )");
        sbY.append('\n');
        sbY.append(")");
        return sbY.toString();
    }
}
