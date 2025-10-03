package org.smq.smq.model;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Article implements Serializable {
private Long id;

private String libelle;


private double pu;

private double qteStk;

private double qteInit;
private TypeArticle  typeArticle;
}
