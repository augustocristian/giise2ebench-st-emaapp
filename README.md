[![CI/CD Pipeline](https://github.com/augustocristian/giise2ebench-st-emaapp/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/augustocristian/giise2ebench-st-emaapp/actions/workflows/ci.yml?query=branch%3Amain) [![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=augustocristian_giise2ebench-st-emaapp&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=augustocristian_giise2ebench-st-emaapp)

# GIISE2EBench: EmaApp E2E test suite

<p align="center"><img src="img/hero-emaapp.svg" alt="emaapp water points map on a desktop browser and a phone" width="900"/></p>

EmaApp is a water infrastructure management platform to monitor and maintain the water supply network. EmaApp is built
with a Rust, Spring Boot and TypeScript + Bootstrap stack. The system under test lives in `sut/`, which is **not uploaded
yet**.

The benchmark is composed of four test suites, the Java + Selenium one and three migrations to different combinations of
programming languages and E2E test frameworks. For now each suite holds a single test: the login of a citizen.

The relationship between the test cases and the **user stories** that they cover is described in the
[coverage matrix](docs/coverage-matrix.md).

## Cite us

### E2E benchmark

If you use this benchmark, please cite it as below (the same metadata is in [`CITATION.cff`](CITATION.cff)):

> Augusto, C., et al. (TODO: year). *TODO: article title*. TODO: journal, TODO: volume(TODO: issue), TODO: pages. https://doi.org/TODO

```bibtex
@article{TODO_AugustoE2EBenchmark,
  author  = {Augusto, Cristian and TODO},
  title   = {TODO},
  journal = {TODO},
  year    = {TODO},
  volume  = {TODO},
  number  = {TODO},
  pages   = {TODO},
  doi     = {TODO}
}
```

> TODO: placeholder until the article is published; replace every `TODO` field (authors, title, venue, year, DOI).

### System under test (EmaApp)

The SUT does not ship a `CITATION.cff`, so please cite the EmaApp repository (TO-DO: confirm the final URL once the SUT is published):

> TO-DO. *emaapp* [Computer software]. https://github.com/giis-uniovi/retorch-st-emaapp

```bibtex
@software{emaapp,
  author  = {TO-DO},
  title   = {{EmaApp: a platform for the water infrastructure management}},
  url     = {https://github.com/giis-uniovi/retorch-st-emaapp}
}
```

> TODO: placeholder entry, not confirmed with the authors of the SUT. Complete it (full author list, year, version, repository URL and license).

---

<p align="center">
  <a href="https://giis.uniovi.es/"><img src="img/giis-footer.svg" alt="GIIS - Software Engineering Research Group, University of Oviedo" height="28"/></a>
</p>
