package qwsnv;

import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements irjuc.InterfaceC0148irjuc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90871a;
    public final /* synthetic */ irjuc b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f90872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f90873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qwsnv f90874e;

    public /* synthetic */ a(irjuc irjucVar, String str, String str2, qwsnv qwsnvVar, int i2) {
        this.f90871a = i2;
        this.b = irjucVar;
        this.f90872c = str;
        this.f90873d = str2;
        this.f90874e = qwsnvVar;
    }

    @Override // qwsnv.irjuc.InterfaceC0148irjuc
    public final void irjuc(Map map) {
        int i2 = this.f90871a;
        qwsnv qwsnvVar = this.f90874e;
        String str = this.f90873d;
        String str2 = this.f90872c;
        irjuc irjucVar = this.b;
        switch (i2) {
            case 0:
                irjucVar.irjuc(str2, str, qwsnvVar, map);
                break;
            case 1:
                irjucVar.jmjou(str2, str, qwsnvVar, map);
                break;
            case 2:
                irjucVar.cqqlq(str2, str, qwsnvVar, map);
                break;
            default:
                irjucVar.chmha(str2, str, qwsnvVar, map);
                break;
        }
    }
}
