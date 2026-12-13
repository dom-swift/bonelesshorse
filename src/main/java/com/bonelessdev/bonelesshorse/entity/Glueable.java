package com.bonelessdev.bonelesshorse.entity;

/** Exposes the glue behavior added to living entities by the mixin. */
public interface Glueable {
    void bonelesshorse$applyGlue();

    boolean bonelesshorse$isGlued();

    /** Advances the server-side timer independently of the entity's canceled tick. */
    void bonelesshorse$tickGlue();
}
