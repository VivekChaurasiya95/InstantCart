package in.swiggy.dls.im.componentkit.items;

import android.net.Uri;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.m1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i1 implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83851a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i1(Object obj, int i2) {
        this.f83851a = i2;
        this.b = obj;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlaybackStateChanged(int i2) {
        d1 d1Var;
        d1 d1Var2;
        int i3 = this.f83851a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                j1 j1Var = (j1) obj;
                e0 e0Var = j1Var.f83854a;
                if (j1.a(j1Var)) {
                    if (i2 == 3) {
                        ImageView imageView = (ImageView) j1Var.f83855c.get();
                        if (imageView != null) {
                            imageView.setVisibility(4);
                        }
                        if (!j1Var.f83859g) {
                            d1 d1Var3 = e0Var.f83820f;
                            if (d1Var3 != null) {
                                d1Var3.k();
                            }
                            j1Var.f83859g = true;
                        }
                        break;
                    } else if (i2 == 4) {
                        if (!j1Var.f83860h) {
                            d1 d1Var4 = e0Var.f83820f;
                            if (d1Var4 != null) {
                                d1Var4.o();
                            }
                            j1Var.f83860h = true;
                        }
                        com.google.android.exoplayer2.r rVar = j1Var.f83856d;
                        if (rVar != null) {
                            rVar.seekTo(0L);
                            if (Intrinsics.e(j1Var.f83861i, f1.f83826a) && !j1Var.f83864l) {
                                rVar.d0();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                in.swiggy.dls.im.componentkit.items.viewholder.f fVar = (in.swiggy.dls.im.componentkit.items.viewholder.f) obj;
                in.swiggy.android.dls.databinding.e eVar = fVar.u;
                if (in.swiggy.dls.im.componentkit.items.viewholder.f.Q(fVar)) {
                    if (i2 == 3) {
                        com.google.android.exoplayer2.e0 e0Var2 = fVar.x;
                        if (e0Var2 != null && e0Var2.a0()) {
                            ((in.swiggy.android.blpathways.databinding.g) eVar.f44986e).f30562c.setVisibility(4);
                            ((ImageButton) eVar.f44987f).setVisibility(8);
                            if (!fVar.C) {
                                e0 e0Var3 = fVar.y;
                                if (e0Var3 != null && (d1Var = e0Var3.f83820f) != null) {
                                    d1Var.k();
                                }
                                fVar.C = true;
                            }
                            fVar.F = true;
                            fVar.W();
                            break;
                        }
                    } else if (i2 == 4) {
                        if (!fVar.D) {
                            e0 e0Var4 = fVar.y;
                            if (e0Var4 != null && (d1Var2 = e0Var4.f83820f) != null) {
                                d1Var2.o();
                            }
                            fVar.D = true;
                        }
                        fVar.F = false;
                        com.google.android.exoplayer2.e0 e0Var5 = fVar.x;
                        if (e0Var5 != null) {
                            e0Var5.seekTo(0L);
                        }
                        com.google.android.exoplayer2.e0 e0Var6 = fVar.x;
                        if (e0Var6 != null) {
                            e0Var6.v(false);
                        }
                        ((ImageButton) eVar.f44987f).setVisibility(8);
                        ((in.swiggy.android.blpathways.databinding.g) eVar.f44986e).f30562c.setVisibility(8);
                        fVar.W();
                        break;
                    }
                }
                break;
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayerError(PlaybackException playbackException) {
        com.google.android.exoplayer2.x0 x0VarI;
        com.google.android.exoplayer2.v0 v0Var;
        Uri uri;
        e0 e0Var;
        Function2 function2;
        com.google.android.exoplayer2.x0 x0VarI2;
        com.google.android.exoplayer2.v0 v0Var2;
        Uri uri2;
        int i2 = this.f83851a;
        String string = null;
        Object obj = this.b;
        playbackException.getClass();
        switch (i2) {
            case 0:
                j1 j1Var = (j1) obj;
                if (j1.a(j1Var)) {
                    in.swiggy.android.commonsui.exoplayer.f fVar = j1Var.f83857e;
                    if (fVar == null || !fVar.d(playbackException)) {
                        Function2 function3 = j1Var.f83854a.f83821g;
                        com.google.android.exoplayer2.r rVar = j1Var.f83856d;
                        if (rVar != null && (x0VarI = rVar.i()) != null && (v0Var = x0VarI.b) != null && (uri = v0Var.f19772a) != null) {
                            string = uri.toString();
                        }
                        function3.invoke(playbackException, string != null ? string : "");
                    }
                    break;
                }
                break;
            default:
                in.swiggy.dls.im.componentkit.items.viewholder.f fVar2 = (in.swiggy.dls.im.componentkit.items.viewholder.f) obj;
                if (in.swiggy.dls.im.componentkit.items.viewholder.f.Q(fVar2)) {
                    in.swiggy.android.commonsui.exoplayer.f fVar3 = fVar2.A;
                    if ((fVar3 == null || !fVar3.d(playbackException)) && (e0Var = fVar2.y) != null && (function2 = e0Var.f83821g) != null) {
                        com.google.android.exoplayer2.e0 e0Var2 = fVar2.x;
                        if (e0Var2 != null && (x0VarI2 = e0Var2.i()) != null && (v0Var2 = x0VarI2.b) != null && (uri2 = v0Var2.f19772a) != null) {
                            string = uri2.toString();
                        }
                        function2.invoke(playbackException, string != null ? string : "");
                    }
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onRenderedFirstFrame() {
        in.swiggy.android.commonsui.exoplayer.f fVar;
        in.swiggy.android.commonsui.exoplayer.f fVar2;
        int i2 = this.f83851a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                j1 j1Var = (j1) obj;
                if (j1.a(j1Var) && (fVar = j1Var.f83857e) != null) {
                    fVar.c();
                }
                break;
            default:
                in.swiggy.dls.im.componentkit.items.viewholder.f fVar3 = (in.swiggy.dls.im.componentkit.items.viewholder.f) obj;
                if (in.swiggy.dls.im.componentkit.items.viewholder.f.Q(fVar3) && (fVar2 = fVar3.A) != null) {
                    fVar2.c();
                }
                break;
        }
    }
}
