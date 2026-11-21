package com.epitech.nightescape.minigames;

import java.util.List;

/**Epreuve 2 : reconnaître une relation entre classes. */
public class ClassRelationshipTrial extends Trial {

    /**
     * Crée l'épreuve.
     */
    public ClassRelationshipTrial() {
        super(
            "Dans le système, la Final Defense contient ses trois épreuves : "
                + "elles sont créées avec elle et disparaissent avec elle.\n\n"
                + "Quelle relation est-ce ?",
            List.of(
                "Une association",
                "Une composition",
                "Une dépendance",
                "Un héritage"
            ),
            1
        );
    }
}
