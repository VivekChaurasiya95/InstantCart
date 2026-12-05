package com.swiggy.android.dw.renderer.view.ui.view;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.camera.core.b0;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.source.z0;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.x0;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.properties.b7;
import com.swiggy.android.dw.schema.properties.e0;
import com.swiggy.android.dw.schema.properties.j7;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends StyledPlayerView {
    public final com.swiggy.android.dw.renderer.view.h B;
    public final Function1 C;
    public final c0 D;
    public final z0 E;
    public final k F;

    /* JADX WARN: Illegal instructions before constructor call */
    public l(com.swiggy.android.dw.renderer.view.h hVar, g1 g1Var, Function1 function1, q0 q0Var) {
        hVar.getClass();
        q0Var.getClass();
        Context context = hVar.f25691a;
        List list = g1Var.f26026c.r;
        e0.Companion.getClass();
        AttributeSet attributeSetAsAttributeSet = null;
        if (list.contains(new e0(1001))) {
            Context context2 = hVar.f25691a;
            int i2 = com.swiggy.android.dw.renderer.view.g.textured_player_view;
            context2.getClass();
            XmlResourceParser xml = context2.getResources().getXml(i2);
            try {
                xml.next();
                xml.nextTag();
                attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            } catch (Exception unused) {
            }
        }
        super(context, attributeSetAsAttributeSet);
        this.B = hVar;
        this.C = function1;
        this.D = q0Var;
        this.F = new k(this);
        int i3 = 0;
        setUseController(false);
        setKeepContentOnPlayerReset(true);
        int i4 = g1Var.f26031h;
        b7.Companion.getClass();
        if (i4 != 1) {
            if (i4 == 2) {
                i3 = 4;
            } else if (i4 == 3) {
                i3 = 3;
            }
        }
        setResizeMode(i3);
        j7 j7Var = g1Var.f26027d;
        if (j7Var != null) {
            String str = (String) ((VideoView$addVideoView$1) function1).invoke(j7Var);
            in.swiggy.android.mxn.feature.dynamicwidget.h hVar2 = hVar.f25696g;
            hVar2.getClass();
            in.swiggy.android.commonsui.exoplayer.datasource.a aVarProvideDataSourceForVideo = VideoPlayerUtil.INSTANCE.provideDataSourceForVideo(hVar2.b, hVar2.f58804c);
            b0 b0Var = new b0(new com.google.android.exoplayer2.extractor.h(), 25);
            w wVar = new w();
            x0 x0VarA = x0.a(Uri.parse(str));
            x0VarA.b.getClass();
            x0VarA.b.getClass();
            x0VarA.b.getClass();
            this.E = new z0(x0VarA, aVarProvideDataSourceForVideo, b0Var, com.google.android.exoplayer2.drm.g.f17176a, wVar, 1048576);
        }
    }

    public final void setPlayerPosition(long j2) {
        o1 player = getPlayer();
        if (player != null) {
            player.seekTo(j2);
        }
    }
}
